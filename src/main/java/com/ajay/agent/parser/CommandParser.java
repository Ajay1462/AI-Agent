package com.ajay.agent.parser;

import com.ajay.agent.model.CommandType;

public class CommandParser {

    public CommandType parse(String command) {

        command = command.toLowerCase();

        // Dashboard
        if (command.contains("dashboard")) {
            return CommandType.RUN_DASHBOARD;
        }

        // Failed Tests
        if (command.contains("failed")) {
            return CommandType.RUN_FAILED_TESTS;
        }

        // Smoke
        if (command.contains("smoke")) {
            return CommandType.RUN_SMOKE;
        }

        // History
        if (command.contains("history")) {
            return CommandType.SHOW_HISTORY;
        }

        // Last execution
        if (command.contains("last")) {

            if (command.contains("execution") || command.contains("run")) {
                return CommandType.LAST_EXECUTION;
            }

            if (command.contains("command")) {
                return CommandType.RUN_PREVIOUS;
            }
        }

        // Previous command
        if (command.contains("previous")) {
            return CommandType.RUN_PREVIOUS;
        }

        return CommandType.UNKNOWN;
    }
}