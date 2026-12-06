package com.uni.autoweb.controllers;

import java.util.List;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uni.autoweb.dto.PostMessageRequest;
import com.uni.autoweb.model.Message;
import com.uni.autoweb.model.Response;
import com.uni.autoweb.model.UserPrincipal;
import com.uni.autoweb.services.MessageService;

@RestController
@RequestMapping("/messages")
public class MessageController {

    MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }
    
    @GetMapping
    public List<Message> getMessagesByUserId(@AuthenticationPrincipal UserPrincipal userPrincipal) { // TODO: GetMessageRequest record returning pairs of messages and responses
        return messageService.getMessagesByUserId(userPrincipal.getId());
    }

    @PostMapping
    public Response postMessage(@AuthenticationPrincipal UserPrincipal userPrincipal, @RequestBody PostMessageRequest request) {
        return messageService.postMessage(userPrincipal.getId(), request.content(), request.model());
    }
}