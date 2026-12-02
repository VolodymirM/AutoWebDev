package com.uni.autoweb.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uni.autoweb.dataentities.Message;
import com.uni.autoweb.services.MessageService;

@RestController
@RequestMapping("/messages")
public class MessageController {

    MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/")
    public Message getMessage() {
        return new Message(Long.valueOf(123), "Hello, World!");
    }

    @PostMapping("/{userId}")
    public void postMessage(@PathVariable Long userId, @RequestBody String content) {
        Message message = new Message(userId, content);
        messageService.postMessage(message);
    }
    
    

}
