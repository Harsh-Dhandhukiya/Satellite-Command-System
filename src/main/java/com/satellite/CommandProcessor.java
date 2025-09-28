package com.satellite;

import com.satellite.command.*;
import java.util.Scanner;

/**
 * Encapsulates the main application loop and user input processing.
 * This design avoids primitive boolean flags in the main method,
 * adhering to the project's quality standards.
 */
public class CommandProcessor {
    private final Scanner scanner;
    private final Satellite satellite;
    private final SatelliteControlSystem controlSystem;
    private boolean isRunning;

    public CommandProcessor() {
        this.scanner = new Scanner(System.in);
        this.satellite = new Satellite();
        this.controlSystem = new SatelliteControlSystem();
        this.isRunning = false;
    }

    /**
     * Starts the interactive command-line session.
     */
    public void start() {
        this.isRunning = true;
        System.out.println("--- Satellite Command System Initialized ---");
        System.out.println("Current State: " + satellite.getStatus());
        System.out.println("Enter commands (e.g., 'rotate South', 'activatePanels', 'collectData', 'status', 'exit'):");

        while (isRunning) {
            System.out.print("> ");
            String input = scanner.nextLine();
            processInput(input);
        }
        scanner.close();
    }

    /**
     * Parses the raw user input and executes the corresponding command.
     * The 'exit' command is handled here to gracefully terminate the loop.
     * @param input The raw command string from the user.
     */
    private void processInput(String input) {
        String[] parts = input.trim().split("\\s+");
        String commandName = parts.length > 0 ? parts[0].toLowerCase() : "";
        Command commandToExecute = null;

        switch (commandName) {
            case "rotate":
                if (parts.length > 1) {
                    commandToExecute = new RotateCommand(satellite, parts[1]);
                } else {
                    System.out.println("Error: 'rotate' command requires a direction.");
                }
                break;
            case "activatepanels":
                commandToExecute = new ActivatePanelsCommand(satellite);
                break;
            case "deactivatepanels":
                commandToExecute = new DeactivatePanelsCommand(satellite);
                break;
            case "collectdata":
                commandToExecute = new CollectDataCommand(satellite);
                break;
            case "status":
                System.out.println("Current State: " + satellite.getStatus());
                break;
            case "exit":
                this.isRunning = false; // Gracefully terminate the loop
                System.out.println("Shutting down Satellite Command System.");
                break;
            default:
                 if (!commandName.isEmpty()) {
                    System.out.println("Error: Unknown command '" + commandName + "'.");
                }
                break;
        }

        if (commandToExecute != null) {
            controlSystem.addCommand(commandToExecute);
            controlSystem.executeCommands();
            System.out.println("New State: " + satellite.getStatus());
        }
    }
}
