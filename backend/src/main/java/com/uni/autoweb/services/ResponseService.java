package com.uni.autoweb.services;

import org.springframework.stereotype.Service;

import com.uni.autoweb.dataentities.LLM;
import com.uni.autoweb.dataentities.Message;
import com.uni.autoweb.dataentities.Response;

@Service
public class ResponseService {

    public Response generateResponse(Message message, LLM model) { // TODO: Implement response generation logic
        return new Response(message.getUserId(), message.getUserId(), model, message.getContent()); // Placeholder implementation
    }

}
