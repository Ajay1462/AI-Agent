package com.ajay.agent.service;

import com.ajay.agent.ai.AIResponse;
import com.ajay.agent.ai.AIService;
import com.ajay.agent.ai.RuleBasedAI;
import com.ajay.agent.executor.MavenExecutor;
import com.ajay.agent.history.ExecutionHistory;
import com.ajay.agent.history.HistoryManager;
import com.ajay.agent.model.CommandType;
import com.ajay.agent.model.ExecutionResult;
import com.ajay.agent.planner.ExecutionPlan;
import com.ajay.agent.planner.ExecutionPlanner;

import java.time.LocalDateTime;

public class CommandService {

    private final AIService aiService;
    private final MavenExecutor executor;
    private final ExecutionPlanner planner;
    private final HistoryManager historyManager;

    public CommandService() {

        aiService = new RuleBasedAI();
        executor = new MavenExecutor();
        planner = new ExecutionPlanner();
        historyManager = HistoryManager.getInstance();

    }
    public ExecutionResult execute(String userInput) {

        AIResponse response = aiService.understand(userInput);

        CommandType type = response.getCommandType();

        System.out.println("\n========== AI ANALYSIS ==========");
        System.out.println("Reason       : " + response.getReasoning());
        System.out.println("Command      : " + type);
        System.out.println("Browser      : " + response.getBrowser());
        System.out.println("Environment  : " + response.getEnvironment());
        System.out.println("Tags         : " + response.getTags());
        System.out.println("=================================\n");

        // ================= HISTORY =================

        if (type == CommandType.SHOW_HISTORY) {

            System.out.println("\n========== EXECUTION HISTORY ==========");

            if (historyManager.getAllExecutions().isEmpty()) {

                System.out.println("No executions found.");

            } else {

                int i = 1;

                for (ExecutionHistory history : historyManager.getAllExecutions()) {

                    System.out.println(i++ + ".");

                    System.out.println("Command      : " + history.getCommand());
                    System.out.println("Browser      : " + history.getBrowser());
                    System.out.println("Environment  : " + history.getEnvironment());
                    System.out.println("Status       : "
                            + (history.isSuccess() ? "SUCCESS" : "FAILED"));
                    System.out.println("Time         : "
                            + history.getExecutionTime() + " ms");
                    System.out.println("Executed At  : "
                            + history.getExecutedAt());

                    System.out.println("------------------------------------");
                }
            }

            ExecutionResult result = new ExecutionResult();
            result.setSuccess(true);
            result.setDescription("History Displayed");

            return result;
        }

        // ================= UNKNOWN =================

        if (type == CommandType.UNKNOWN) {

            ExecutionResult result = new ExecutionResult();

            result.setSuccess(false);
            result.setExitCode(-1);
            result.setCommand(userInput);
            result.setDescription("Unknown Command");
            result.setOutput("Sorry, I couldn't understand your request.");

            return result;
        }

        // ================= EXECUTION PLAN =================

        ExecutionPlan plan = planner.createPlan(response);

        System.out.println("========== EXECUTION PLAN ==========");
        System.out.println("Summary      : " + plan.getSummary());
        System.out.println("Executable   : " + plan.isExecutable());
        System.out.println("Command      : " + plan.getCommand());
        System.out.println("====================================\n");

        if (!plan.isExecutable()) {

            ExecutionResult result = new ExecutionResult();

            result.setSuccess(false);
            result.setExitCode(-1);
            result.setDescription("Execution Plan Failed");
            result.setOutput("Unable to build execution command.");

            return result;
        }

        // ================= EXECUTE =================

        ExecutionResult result = executor.execute(response);

        // Save History

        ExecutionHistory history = new ExecutionHistory();

        history.setCommand(response.getCommandType().name());
        history.setBrowser(response.getBrowser());
        history.setEnvironment(response.getEnvironment());
        history.setSuccess(result.isSuccess());
        history.setExecutionTime(result.getExecutionTime());
        history.setExecutedAt(LocalDateTime.now());

        historyManager.save(history);

        System.out.println("\nHistory Count : "
                + historyManager.getAllExecutions().size());

        return result;
    }
}