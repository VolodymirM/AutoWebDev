package com.uni.autoweb.records;

import com.uni.autoweb.dataentities.LLM;

public record PostMessageRequest(String content, LLM model) {

}
