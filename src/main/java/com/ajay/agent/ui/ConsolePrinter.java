package com.ajay.agent.ui;

import com.ajay.agent.model.ExecutionResult;

public class ConsolePrinter {

    public void printBanner() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("         AI TEST AGENT");
        System.out.println("========================================");
        System.out.println();

    }

    public void printResult(ExecutionResult result) {

        System.out.println();

        System.out.println("========================================");
        System.out.println("Execution Completed");
        System.out.println("========================================");

        System.out.println("Description : " + result.getDescription());

        System.out.println();
        System.out.println("----------- Maven Output -----------");
        System.out.println(result.getOutput());

        System.out.println("------------------------------------");
        System.out.println("Status       : " +
                (result.isSuccess() ? "SUCCESS" : "FAILED"));
        System.out.println("Exit Code    : " + result.getExitCode());
        System.out.println("Time         : " + result.getExecutionTime() + " ms");
        System.out.println("Command      : " + result.getCommand());

        System.out.println("========================================");
    }

}
