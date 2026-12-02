package com.uni.autoweb.services;

import org.springframework.stereotype.Service;

import com.uni.autoweb.dataentities.Message;
import com.uni.autoweb.repositories.MessageRepository;

@Service 
public class MessageService {

    MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public void postMessage(Message message) {
        messageRepository.save(message);
    }

}
