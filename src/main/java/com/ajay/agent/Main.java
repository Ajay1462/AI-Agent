package com.ajay.agent;

import com.ajay.agent.model.ExecutionResult;
import com.ajay.agent.service.CommandService;
import com.ajay.agent.ui.ConsolePrinter;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ConsolePrinter printer = new ConsolePrinter();
        CommandService commandService = new CommandService();

        printer.printBanner();

        while (true) {

            System.out.print("\nEnter Command : ");

            String command = scanner.nextLine();

            if (command.equalsIgnoreCase("exit")) {
                System.out.println("Exiting AI Test Agent...");
                break;
            }

            ExecutionResult result = commandService.execute(command);

            printer.printResult(result);
        }

        scanner.close();
    }
}