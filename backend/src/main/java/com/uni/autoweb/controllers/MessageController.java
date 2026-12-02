package com.uni.autoweb.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uni.autoweb.dataentities.Message;
import com.uni.autoweb.dataentities.PostMessageRequest;
import com.uni.autoweb.dataentities.Response;
import com.uni.autoweb.services.MessageService;

@RestController
@RequestMapping("/messages/{userId}")
public class MessageController {

    MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }
    
    @GetMapping
    public List<Message> getMessagesByUserId(@PathVariable Long userId) {
        return messageService.getMessagesByUserId(userId);
    }

    @PostMapping
    public Response postMessage(@PathVariable Long userId, @RequestBody PostMessageRequest request) {
        Message message = new Message(userId, request.content());
        return messageService.postMessage(message, request.model());
    }
}