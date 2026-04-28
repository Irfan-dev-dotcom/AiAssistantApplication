package com.example.Ai.assistant.service;

import com.example.Ai.assistant.model.ChatRequest;
import com.example.Ai.assistant.model.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.Document;
import java.util.List;

@Service
public class ChatService {

    @Autowired private PromptService promptService;
    @Autowired private QueryService queryService;
    @Autowired private RetrievalService retrievalService;
    @Autowired private MemoryService memoryService;

    @Autowired private ChatClient chatClient;

    public ChatResponse processChat(ChatRequest request) {

        String conversationId = request.getConversationId();

        // 1. Load memory
        String history = memoryService.getMemory(conversationId);

        // 2. Transform Query
        String transformedQuery = queryService.transform(request.getMessage());

        // 3. Retrieve documents
        List<Document> docs = retrievalService.retrieve(transformedQuery);

        // 4. Build prompt
        String prompt = promptService.buildPrompt(
                request.getMessage(),
                history,
                docs
        );

        // 5. Call LLM
        String response = chatClient.call(prompt);

        // 6. Save memory
        memoryService.save(conversationId, request.getMessage(), response);

        return new ChatResponse(response);
    }
}