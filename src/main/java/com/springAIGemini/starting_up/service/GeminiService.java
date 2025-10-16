package com.springAIGemini.starting_up.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class GeminiService {
    private final Client client;

    public String askGemini(String prompt){
        try {
            log.info("Processing prompt: {}", prompt);

            GenerateContentResponse response = client.models.generateContent(
                    "gemini-2.5-flash",
                    prompt,
                    null
            );

            String result = response.text();
            log.info("Successfully generated response");
            return result;

        } catch (Exception e) {
            log.error("Error calling Gemini API: {}", e.getMessage());
            return "I apologize, but I'm having trouble processing your request right now. Please try again later.";
        }
    }
}