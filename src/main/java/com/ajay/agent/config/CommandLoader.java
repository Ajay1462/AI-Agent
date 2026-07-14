package com.ajay.agent.config;

import com.ajay.agent.model.CommandConfig;
import com.ajay.agent.model.CommandType;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Map;

public class CommandLoader {

    private Map<String, CommandConfig> commands;

    public CommandLoader() {
        loadCommands();
    }

    private void loadCommands() {

        try {

            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream =
                    getClass().getClassLoader().getResourceAsStream("commands.json");

            if (inputStream == null) {
                throw new RuntimeException("commands.json not found");
            }

            commands = mapper.readValue(
                    inputStream,
                    new TypeReference<Map<String, CommandConfig>>() {
                    });

        } catch (Exception e) {
            throw new RuntimeException("Unable to load commands.json", e);
        }

    }

    public CommandConfig getCommand(CommandType commandType) {
        return commands.get(commandType.name());
    }

    // NEW METHOD
    public Map<String, CommandConfig> getAllCommands() {
        return commands;
    }
}