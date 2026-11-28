package com.uni.autoweb.dataentities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor 
public class Response {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long messageId;
    private LLM model;
    private LocalDateTime createdAt;
    private String content;

    public Response(Long userId, Long messageId, LLM model, String content) {
        this.userId = userId;
        this.messageId = messageId;
        this.model = model;
        this.createdAt = LocalDateTime.now();
        this.content = content;
    }
}
