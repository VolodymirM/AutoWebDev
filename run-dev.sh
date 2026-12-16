#!/usr/bin/env bash
set -euo pipefail

ROOT="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"

(
  cd "$ROOT/llm"
  MODEL_DEVICE=auto "$ROOT/.venv/Scripts/python.exe" llm_service.py # --model repos_epoch1  -  use the specified model folder under llm/running/models to load a specific fine-tuned model
) &
llm_pid=$!

(
  cd "$ROOT/backend"
  ./mvnw spring-boot:run
) &
backend_pid=$!

cleanup() {
  kill "$llm_pid" "$backend_pid" 2>/dev/null || true
}
trap cleanup EXIT INT TERM

wait