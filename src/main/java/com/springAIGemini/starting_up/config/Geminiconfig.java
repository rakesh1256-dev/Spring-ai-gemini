package com.springAIGemini.starting_up.config;

import com.google.genai.Client;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Geminiconfig {
    @Bean
    public Client geminiClient(){
        return new Client();
    }
}
