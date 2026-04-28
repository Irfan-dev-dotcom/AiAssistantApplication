package com.example.Ai.assistant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.Document;
import java.util.List;

@Service
public class RetrievalService {

    @Autowired
    private VectorStore vectorStore;

    public List<Document> retrieve(String query) {

        return vectorStore.similaritySearch(query);
    }
}