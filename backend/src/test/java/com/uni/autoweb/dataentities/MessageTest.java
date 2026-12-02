package com.uni.autoweb.dataentities;

import org.junit.jupiter.api.Test;

public class MessageTest {

    @Test 
    public void testMessageCreation() {
        Message message = new Message(1L, "Hello");
        assert message.getUserId() == 1L;
        assert message.getContent().equals("Hello");
        System.out.println(message);
    }

}
