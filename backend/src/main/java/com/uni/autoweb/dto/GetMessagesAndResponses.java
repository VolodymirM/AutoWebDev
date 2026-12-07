package com.uni.autoweb.dto;

import java.util.List;

public record GetMessagesAndResponses(List<MessageAndResponsePair> turns) {}