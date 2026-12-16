import os
import threading
import torch
import argparse
import uvicorn

from contextlib import asynccontextmanager
from pathlib import Path
from fastapi import FastAPI, Request
from pydantic import BaseModel, Field
from typing import Any
from peft import PeftConfig, PeftModel
from transformers import (
    AutoModelForCausalLM,
    AutoTokenizer,
    BitsAndBytesConfig,
)

MODEL_DIR = Path(__file__).resolve().parent / "running/models"
DEFAULT_MODEL = "Qwen/Qwen2.5-Coder-3B-Instruct"
MODEL_PATH = DEFAULT_MODEL


def load_model():
    model_source = MODEL_PATH
    source_path = Path(model_source).expanduser()
    is_adapter = source_path.is_dir() and (source_path / "adapter_config.json").is_file()

    if is_adapter:
        adapter_config = PeftConfig.from_pretrained(str(source_path))
        base_model_name = adapter_config.base_model_name_or_path
        if not base_model_name:
            raise RuntimeError(f"No base model specified in {source_path}")
    else:
        base_model_name = model_source

    requested_device = os.environ.get("MODEL_DEVICE", "auto").lower()
    if requested_device not in {"auto", "cpu", "cuda"}:
        raise RuntimeError("MODEL_DEVICE must be auto, cpu, or cuda")
    if requested_device == "cuda" and not torch.cuda.is_available():
        raise RuntimeError("CUDA was requested but no CUDA GPU is available")

    device = (
        "cuda" if requested_device == "auto" and torch.cuda.is_available()
        else "cpu" if requested_device == "auto"
        else requested_device
    )
    model_options: dict[str, Any] = {
        "low_cpu_mem_usage": True,
        "use_kernels": False,
    }

    if device == "cuda":
        model_options.update({
            "quantization_config": BitsAndBytesConfig(
                load_in_4bit=True,
                bnb_4bit_quant_type="nf4",
                bnb_4bit_compute_dtype=torch.float16,
                bnb_4bit_use_double_quant=True,
            ),
            "dtype": torch.float16,
            "device_map": {"": 0},
        })

    tokenizer = AutoTokenizer.from_pretrained(base_model_name)
    if tokenizer.pad_token_id is None:
        if tokenizer.eos_token is None:
            raise RuntimeError("Tokenizer has neither a pad token nor an EOS token")
        tokenizer.pad_token = tokenizer.eos_token

    model = AutoModelForCausalLM.from_pretrained(
        base_model_name,
        **model_options,
    )
    
    if is_adapter:
        model = PeftModel.from_pretrained(model, str(source_path))

    model.eval()
    model.config.pad_token_id = tokenizer.pad_token_id
    return torch, model, tokenizer, device


@asynccontextmanager
async def lifespan(app: FastAPI):
    app.state.torch, app.state.model, app.state.tokenizer, app.state.device = (
        load_model()
    )
    app.state.generation_lock = threading.Lock()
    yield


app = FastAPI(lifespan=lifespan)


class GenerateRequest(BaseModel):
    prompt: str = Field(min_length=1, max_length=20_000)
    system_prompt: str = "You are a helpful coding assistant."
    max_new_tokens: int = Field(default=128, ge=1, le=1024)
    temperature: float = Field(default=0.7, ge=0, le=2)
    top_p: float = Field(default=0.9, gt=0, le=1)


@app.get("/health")
def health(request: Request):
    return {"status": "ok", "device": request.app.state.device}


@app.post("/generate")
def generate(body: GenerateRequest, request: Request):
    torch = request.app.state.torch
    model = request.app.state.model
    tokenizer = request.app.state.tokenizer
    device = request.app.state.device

    messages = [
        {"role": "system", "content": body.system_prompt},
        {"role": "user", "content": body.prompt},
    ]
    encoded = tokenizer.apply_chat_template(
        messages,
        tokenize=True,
        add_generation_prompt=True,
        return_tensors="pt",
        return_dict=True,
        truncation=True,
        max_length=2048,
    )
    encoded = {key: value.to(device) for key, value in encoded.items()}

    options = {
        "max_new_tokens": body.max_new_tokens,
        "pad_token_id": tokenizer.pad_token_id,
        "do_sample": body.temperature > 0,
    }
    if body.temperature > 0:
        options["temperature"] = body.temperature
        options["top_p"] = body.top_p

    with request.app.state.generation_lock, torch.inference_mode():
        output = model.generate(**encoded, **options)

    input_length = encoded["input_ids"].shape[-1]
    text = tokenizer.decode(
        output[0, input_length:],
        skip_special_tokens=True,
    ).strip()
    return {"response": text}

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument(
        "--model",
        default=None,
        help="Folder name under llm/running/models (e.g., 'model_name'); omit to use the default Qwen model.",
    )
    args = parser.parse_args()

    global MODEL_PATH
    if args.model is None:
        MODEL_PATH = DEFAULT_MODEL
    else:
        model_dir = (MODEL_DIR / args.model).resolve()
        if not model_dir.is_dir() or model_dir.parent != MODEL_DIR.resolve():
            parser.error(f"Model folder must exist directly under {MODEL_DIR}")
        MODEL_PATH = str(model_dir)

    uvicorn.run(app, host="127.0.0.1", port=8000)


if __name__ == "__main__":
    main()