package com.example.Ai.assistant.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MemoryService {

    private Map<String, List<String>> memory = new HashMap<>();

    public String getMemory(String conversationId) {
        return String.join("\n", memory.getOrDefault(conversationId, new ArrayList<>()));
    }

    public void save(String id, String user, String ai) {
        memory.computeIfAbsent(id, k -> new ArrayList<>())
                .add("User: " + user + "\nAI: " + ai);
    }
}