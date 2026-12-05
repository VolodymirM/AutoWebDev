package com.uni.autoweb.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uni.autoweb.dataentities.LLM;
import com.uni.autoweb.dataentities.Message;
import com.uni.autoweb.dataentities.Response;
import com.uni.autoweb.repositories.ResponseRepository;

@Service
public class ResponseService {

    private final ResponseRepository responseRepository;

    public ResponseService(ResponseRepository responseRepository) {
        this.responseRepository = responseRepository;
    }

    public Response generateResponse(Message message, LLM model) { // TODO: Implement response generation logic using a separate service for LLM connection, place responce into database
        return new Response(message.getUserId(), message.getUserId(), model, message.getContent()); // Placeholder implementation
    }

    public List<Response> getResponsesByUserId(Long userId) {
        return responseRepository.findByUserIdOrderByMessageIdAsc(userId);
    }
}