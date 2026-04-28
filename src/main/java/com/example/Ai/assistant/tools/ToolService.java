package com.example.Ai.assistant.tools;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ToolService {

    public String callTool(String toolName, String input) {

        switch (toolName) {
            case "calculator":
                return "Result: " + eval(input);

            case "date":
                return LocalDate.now().toString();

            default:
                return "Unknown tool";
        }
    }

    private int eval(String input) {
        return Integer.parseInt(input); // simple demo
    }
}