package com.ajay.agent.planner;

import com.ajay.agent.ai.AIResponse;
import com.ajay.agent.builder.CommandBuilder;

public class ExecutionPlanner {

    private final CommandBuilder builder = new CommandBuilder();

    public ExecutionPlan createPlan(AIResponse response) {

        ExecutionPlan plan = new ExecutionPlan();

        String command = builder.build(response);

        plan.setCommand(command);

        plan.setExecutable(command != null);

        String summary =
                "Execute "
                        + response.getCommandType()
                        + " on "
                        + response.getBrowser()
                        + " in "
                        + response.getEnvironment();

        plan.setSummary(summary);

        return plan;
    }
}