package com.uni.autoweb.services.llm;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class GroqServiceTest {
    @Autowired
    private GroqService groqService;
    
    private static final String PROMPT = "Write a simple Java function sum(int a, int b) that adds two numbers";

    @Test
    public void testGenerateWithAllam2_7b() {
        assertGeneratesResponse("allam-2-7b");
    }

    @Test
    public void testGenerateWithGptOss120b() {
        assertGeneratesResponse("openai/gpt-oss-120b");
    }

    @Test
    public void testGenerateWithGptOss20b() {
        assertGeneratesResponse("openai/gpt-oss-20b");
    }

    @Test
    public void testGenerateWithQwen38_27b() {
        assertGeneratesResponse("qwen/qwen3.8-27b");
    }

    private void assertGeneratesResponse(String model) {
        String result = groqService.generate(model, PROMPT);
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isBlank());
        Assertions.assertTrue(result.contains("int sum(int a, int b)"));
        System.out.println("Model: " + model + "\n");
        System.out.println(result + "\n");
    }
}
