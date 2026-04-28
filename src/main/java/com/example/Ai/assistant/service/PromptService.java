package com.example.Ai.assistant.service;

import org.springframework.stereotype.Service;

import javax.swing.text.Document;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PromptService {

    public String buildPrompt(String userInput, String history, List<Document> docs) {

        String context = docs.stream()
                .map(Document::getContent)
                .collect(Collectors.joining("\n"));

        return """
                SYSTEM:
                You are an intelligent AI assistant.

                HISTORY:
                %s

                CONTEXT:
                %s

                USER:
                %s

                ANSWER:
                """.formatted(history, context, userInput);
    }
}