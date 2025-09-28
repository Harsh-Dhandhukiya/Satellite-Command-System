package com.satellite.command;

/**
 * The Command interface declares a single method for executing a command.
 * All concrete command classes must implement this interface.
 * Using @FunctionalInterface is a best practice for interfaces with a single abstract method.
 */
@FunctionalInterface
public interface Command {
    /**
     * This method will be implemented by all concrete command classes to
     * encapsulate a specific action on the receiver (the Satellite).
     */
    void execute();
}
