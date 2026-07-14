package com.ajay.agent.ai;

import com.ajay.agent.model.CommandType;
import com.ajay.agent.parser.CommandParser;

public class RuleBasedAI implements AIService {

    private final CommandParser parser = new CommandParser();

    @Override
    public AIResponse understand(String prompt) {

        prompt = prompt.toLowerCase().trim();

        AIResponse response = new AIResponse();

        // Detect command
        CommandType commandType = parser.parse(prompt);
        response.setCommandType(commandType);

        // Reasoning
        response.setReasoning("Matched using rule-based parser");

        // Browser Detection
        if (prompt.contains("firefox")) {
            response.setBrowser("firefox");
        } else if (prompt.contains("edge")) {
            response.setBrowser("edge");
        } else if (prompt.contains("chrome")) {
            response.setBrowser("chrome");
        } else {
            response.setBrowser("chrome"); // Default
        }

        // Environment Detection
        if (prompt.contains("uat")) {
            response.setEnvironment("UAT");
        } else if (prompt.contains("prod")) {
            response.setEnvironment("PROD");
        } else if (prompt.contains("qa")) {
            response.setEnvironment("QA");
        } else {
            response.setEnvironment("QA"); // Default
        }

        // Tag Detection
        if (prompt.contains("smoke")) {
            response.setTags("@Smoke");
        } else if (prompt.contains("regression")) {
            response.setTags("@Regression");
        } else if (prompt.contains("sanity")) {
            response.setTags("@Sanity");
        } else {
            response.setTags(null);
        }

        return response;
    }
}