package com.satellite;

/**
 * The main entry point for the application.
 * Its single responsibility is to initialize and start the CommandProcessor.
 */
public class Main {
    public static void main(String[] args) {
        // Create the processor that runs the application
        CommandProcessor processor = new CommandProcessor();
        
        // Start the interactive session
        processor.start();
    }
}
