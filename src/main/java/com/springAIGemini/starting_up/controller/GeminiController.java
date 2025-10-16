package com.springAIGemini.starting_up.controller;

import com.springAIGemini.starting_up.service.GeminiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gemini")
@RequiredArgsConstructor
public class GeminiController {
    private final GeminiService geminiService;

    @PostMapping("/ask")
    public String askGeminiAPI(@RequestBody String prompt){
        return geminiService.askGemini(prompt);
    }

    // Optional: Add a GET endpoint for simple testing
    @GetMapping("/ask")
    public String askGeminiGet(@RequestParam String prompt) {
        return geminiService.askGemini(prompt);
    }
}