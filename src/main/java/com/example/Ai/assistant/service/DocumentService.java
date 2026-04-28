package com.example.Ai.assistant.service;

import org.springframework.stereotype.Service;

import javax.swing.text.Document;
import java.util.Arrays;
import java.util.List;

@Service
public class DocumentService {

    public List<Document> processText(String text) {

        // Split text
        List<String> chunks = split(text);

        // Convert to Document
        return chunks.stream()
                .map(c -> new Document(c))
                .toList();
    }

    private List<String> split(String text) {
        return Arrays.asList(text.split("\\."));
    }
}