package com.uni.autoweb.dto;

import com.uni.autoweb.model.Message;
import com.uni.autoweb.model.Response;

public record MessageAndResponsePair(Message message, Response response) {}
