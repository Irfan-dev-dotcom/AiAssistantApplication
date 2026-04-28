package com.example.Ai.assistant.model;

public class ChatResponse {

    private String response;
    private String conversationId;
    private long timestamp;

    public ChatResponse() {}

    public ChatResponse(String response) {
        this.response = response;
        this.timestamp = System.currentTimeMillis();
    }

    public ChatResponse(String response, String conversationId) {
        this.response = response;
        this.conversationId = conversationId;
        this.timestamp = System.currentTimeMillis();
    }

    // Getters & Setters
    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String getConversationId() {
        return conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}