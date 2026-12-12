package com.uni.autoweb.services.llm;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class GeminiServiceTest {
    @Autowired
    private GeminiService geminiService;
    
    private static final String PROMPT = "Write a simple Java function sum(int a, int b) that adds two numbers";
    private String model;
    
    @Test
    public void testGenerateWithGemini4Hydrogen() {
        model = "gemini-4-hydrogen";
        String result = geminiService.generate(model, PROMPT);
        printResult(model, result);
    }

    @Test
    public void testGenerateWithGemini38Flash() {
        model = "gemini-3.8-flash";
        String result = geminiService.generate(model, PROMPT);
        printResult(model, result);
    }

    @Test
    public void testGenerateWithGemini36Flash() {
        model = "gemini-3.6-flash";
        String result = geminiService.generate(model, PROMPT);
        printResult(model, result);
    }

    @Test
    public void testGenerateWithGemini35FlashLite() {
        model = "gemini-3.5-flash-lite";
        String result = geminiService.generate(model, PROMPT);
        printResult(model, result);
    }

    @Test
    public void testGenerateWithGemini31FlashLite() {
        model = "gemini-3.1-flash-lite";
        String result = geminiService.generate(model, PROMPT);
        printResult(model, result);
    }

    private void printResult(String model, String result) {
        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.contains("sum(int a, int b)"));
        System.out.println("Model: " + model + "\n");
        System.out.println(result + "\n");
    }
}
