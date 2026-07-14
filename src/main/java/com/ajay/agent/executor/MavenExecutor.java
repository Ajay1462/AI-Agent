package com.ajay.agent.executor;

import com.ajay.agent.ai.AIResponse;
import com.ajay.agent.builder.CommandBuilder;
import com.ajay.agent.config.CommandLoader;
import com.ajay.agent.model.CommandConfig;
import com.ajay.agent.model.CommandType;
import com.ajay.agent.model.ExecutionResult;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public class MavenExecutor {

    private static final String PROJECT_PATH = "/Users/ajay/Desktop/Ebay";

    private final CommandLoader commandLoader;
    private final CommandBuilder commandBuilder;

    public MavenExecutor() {
        commandLoader = new CommandLoader();
        commandBuilder = new CommandBuilder();
    }

    public ExecutionResult execute(AIResponse response) {

        CommandType commandType = response.getCommandType();

        CommandConfig config = commandLoader.getCommand(commandType);

        ExecutionResult result = new ExecutionResult();

        if (config == null) {

            result.setSuccess(false);
            result.setExitCode(-1);
            result.setDescription("No command found.");
            result.setOutput("");

            return result;
        }

        result.setDescription(config.getDescription());

        String command = commandBuilder.build(response);

        result.setCommand(command);

        if (command == null || command.isEmpty()) {

            result.setSuccess(false);
            result.setExitCode(-1);
            result.setOutput("No command configured for : " + commandType);

            return result;
        }

        long startTime = System.currentTimeMillis();

        try {

            ProcessBuilder builder = new ProcessBuilder();

            builder.command("sh", "-c", command);

            builder.directory(new File(PROJECT_PATH));

            builder.redirectErrorStream(true);

            Process process = builder.start();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()));

            StringBuilder output = new StringBuilder();

            String line;

            while ((line = reader.readLine()) != null) {

                output.append(line)
                        .append(System.lineSeparator());

            }

            int exitCode = process.waitFor();

            long endTime = System.currentTimeMillis();

            result.setOutput(output.toString());
            result.setExitCode(exitCode);
            result.setExecutionTime(endTime - startTime);
            result.setSuccess(exitCode == 0);

            return result;

        } catch (Exception e) {

            result.setSuccess(false);
            result.setExitCode(-1);
            result.setOutput(e.getMessage());

            return result;
        }
    }
}