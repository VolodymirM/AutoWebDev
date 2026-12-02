package com.uni.autoweb.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uni.autoweb.dataentities.LLM;
import com.uni.autoweb.dataentities.Message;
import com.uni.autoweb.dataentities.Response;
import com.uni.autoweb.repositories.MessageRepository;

@Service 
public class MessageService {

    private final MessageRepository messageRepository;
    private final ResponseService responseService;

    public MessageService(MessageRepository messageRepository, ResponseService responseService) {
        this.messageRepository = messageRepository;
        this.responseService = responseService;
    }

    public List<Message> getMessagesByUserId(Long userId) {
        return messageRepository.findByUserIdOrderByCreatedAtAsc(userId);
    }

    public Response postMessage(Message message, LLM model) {
        messageRepository.save(message);
        return responseService.generateResponse(message, model);
    }

}
