package com.example.Ai.assistant.service;

import org.springframework.stereotype.Service;

@Service
public class QueryService {

    public String transform(String query) {

        // Rewrite Query
        query = rewrite(query);

        // Expand Query
        query = expand(query);

        return query;
    }

    private String rewrite(String q) {
        return q.trim(); // advanced: use LLM
    }

    private String expand(String q) {
        return q + " detailed explanation";
    }
}