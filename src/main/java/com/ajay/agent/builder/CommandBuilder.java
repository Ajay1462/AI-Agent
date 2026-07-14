package com.ajay.agent.builder;

import com.ajay.agent.ai.AIResponse;
import com.ajay.agent.config.CommandLoader;
import com.ajay.agent.model.CommandConfig;

public class CommandBuilder {

    private final CommandLoader loader = new CommandLoader();

    public String build(AIResponse response) {

        CommandConfig config =
                loader.getCommand(response.getCommandType());

        if (config == null) {
            return null;
        }

        StringBuilder command =
                new StringBuilder(config.getCommand());

        if (response.getBrowser() != null) {

            command.append(" -Dbrowser=")
                    .append(response.getBrowser());

        }

        if (response.getEnvironment() != null) {

            command.append(" -Denv=")
                    .append(response.getEnvironment());

        }

        if (response.getTags() != null) {

            command.append(" -Dcucumber.filter.tags=")
                    .append(response.getTags());

        }

        return command.toString();

    }

}
