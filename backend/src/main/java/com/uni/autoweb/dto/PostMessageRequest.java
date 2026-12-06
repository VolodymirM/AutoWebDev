package com.uni.autoweb.dto;

import com.uni.autoweb.model.LLM;

public record PostMessageRequest(String content, LLM model) {
    
}
