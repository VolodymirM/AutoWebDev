package com.uni.autoweb.dataentities;

public enum LLM {

    // TODO: Change model types to actual model types used in the application
    LOCAL("local"),
    REMOTE("remote");

    private final String value;

    LLM(String value) { this.value = value; }
    public String getValue() { return value; }
}