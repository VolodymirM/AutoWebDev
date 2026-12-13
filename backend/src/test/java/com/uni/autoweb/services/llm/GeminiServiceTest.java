package com.uni.autoweb.services.llm;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class GeminiServiceTest {
    @Autowired
    private GeminiService geminiService;
    private final GeminiService.Models models = new GeminiService.Models();
    private static final String PROMPT = "Write a simple Java function sum(int a, int b) that adds two numbers";
    
    @Test
    public void testGenerateWithGemini4Hydrogen() {
        assertGeneratesResponse("gemini-4-hydrogen");
    }

    @Test
    public void testGenerateWithGemini38Flash() {
        assertGeneratesResponse("gemini-3.8-flash");
    }

    @Test
    public void testGenerateWithGemini36Flash() {
        assertGeneratesResponse("gemini-3.6-flash");
    }

    @Test
    public void testGenerateWithGemini35FlashLite() {
        assertGeneratesResponse("gemini-3.5-flash-lite");
    }

    @Test
    public void testGenerateWithGemini31FlashLite() {
        assertGeneratesResponse("gemini-3.1-flash-lite");
    }

    @Test
    public void testModelFound() {
        Assertions.assertTrue(models.has("gemini-4-hydrogen"));
        Assertions.assertTrue(models.has("gemini-3.8-flash"));
        Assertions.assertTrue(models.has("gemini-3.6-flash"));
        Assertions.assertTrue(models.has("gemini-3.5-flash-lite"));
        Assertions.assertTrue(models.has("gemini-3.1-flash-lite"));
    }

    @Test
    public void testModelNotFound() {
        Assertions.assertFalse(models.has("non-existent-model"));
    }

    private void assertGeneratesResponse(String model) {
        String result = geminiService.generate(model, PROMPT);
        Assertions.assertNotNull(result);
        Assertions.assertFalse(result.isBlank());
        Assertions.assertTrue(result.contains("int sum(int a, int b)"));
        System.out.println("Model: " + model + "\n");
        System.out.println(result + "\n");
    }
}
