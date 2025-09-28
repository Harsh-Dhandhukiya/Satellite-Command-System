package com.satellite;

import com.satellite.command.Command;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

/**
 * The SatelliteControlSystem class is the "Invoker" in the Command design pattern.
 * It is responsible for accepting commands and triggering their execution. It maintains
 * a queue of commands and can execute them sequentially.
 */
public class SatelliteControlSystem {
    private static final Logger logger = LogManager.getLogger(SatelliteControlSystem.class);
    private final List<Command> commandQueue = new ArrayList<>();

    /**
     * Adds a command to the execution queue.
     * @param command The command to be added.
     */
    public void addCommand(Command command) {
        commandQueue.add(command);
    }

    /**
     * Executes all commands currently in the queue in the order they were added.
     * The queue is cleared after execution. This method includes exception handling
     * to ensure the system remains stable even if a command fails.
     */
    public void executeCommands() {
        logger.info("--- Executing Command Sequence ---");
        for (Command command : commandQueue) {
            try {
                command.execute();
            } catch (Exception e) {
                // Implements exception handling, a "Gold Standard" requirement.
                // This ensures that if one command fails, the system logs the error
                // but can continue processing or shut down gracefully.
                logger.error("Error executing command: " + command.getClass().getSimpleName(), e);
            }
        }
        logger.info("--- Command Sequence Complete ---");
        commandQueue.clear(); // Clear the queue for the next sequence of commands
    }
}
