package com.uni.autoweb.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uni.autoweb.model.Message;
import com.uni.autoweb.model.Response;
import com.uni.autoweb.repositories.ResponseRepository;
import com.uni.autoweb.services.llm.GeminiService;
import com.uni.autoweb.services.llm.GroqService;
import com.uni.autoweb.services.llm.LocalModelService;

@Service
public class ResponseService {
    private final LocalModelService localModelService;
    private final GeminiService geminiService;
    private final GroqService groqService;
    private final GroqService.Models groqModels = new GroqService.Models();
    private final GeminiService.Models geminiModels = new GeminiService.Models();
    private final ResponseRepository responseRepository;

    public ResponseService(LocalModelService localModelService, ResponseRepository responseRepository,
                GeminiService geminiService, GroqService groqService) {
        this.localModelService = localModelService;
        this.responseRepository = responseRepository;
        this.geminiService = geminiService;
        this.groqService = groqService;
    }

    public Response generateResponse(Message message, String model) {
        String content = null;
        if ("local".equals(model))
            content = localModelService.generate(message.getContent());
        else if (groqModels.has(model))
            content = groqService.generate(model, message.getContent());
        else if (geminiModels.has(model))
            content = geminiService.generate(model, message.getContent());
        Response response = new Response(message.getUserId(), message.getId(), model, content);
        responseRepository.save(response);
        return response;
    }

    public List<Response> getResponsesByUserId(Long userId) {
        return responseRepository.findByUserIdOrderByMessageIdAsc(userId);
    }
}