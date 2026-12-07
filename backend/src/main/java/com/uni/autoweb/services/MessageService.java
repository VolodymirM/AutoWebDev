package com.uni.autoweb.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.uni.autoweb.dto.GetMessagesAndResponses;
import com.uni.autoweb.dto.MessageAndResponsePair;
import com.uni.autoweb.model.LLM;
import com.uni.autoweb.model.Message;
import com.uni.autoweb.model.Response;
import com.uni.autoweb.repositories.MessageRepository;

@Service 
public class MessageService {

    private final MessageRepository messageRepository;
    private final ResponseService responseService;

    public MessageService(MessageRepository messageRepository, ResponseService responseService) {
        this.messageRepository = messageRepository;
        this.responseService = responseService;
    }

    public GetMessagesAndResponses getMessagesAndResponsesByUserId(Long userId) {
        List<Message> messages = messageRepository.findByUserIdOrderByCreatedAtAsc(userId);
        List<Response> responses = responseService.getResponsesByUserId(userId);

        Map<Long, Response> responsesByMessageId = new HashMap<>();
        for (Response response : responses) {
            responsesByMessageId.putIfAbsent(response.getMessageId(), response);
        }

        List<MessageAndResponsePair> messageAndResponsePairs = new ArrayList<>();
        for (Message message : messages) {
            Response response = responsesByMessageId.get(message.getId());
            messageAndResponsePairs.add(new MessageAndResponsePair(message, response));
            if (response != null) {
            }
        }

        return new GetMessagesAndResponses(messageAndResponsePairs);
    }

    public Response postMessage(Long userId, String content, LLM model) {
        Message message = new Message(userId, content);
        messageRepository.save(message);
        return responseService.generateResponse(message, model);
    }

}
