package com.satellite.command;

import com.satellite.Satellite;

/**
 * A concrete command implementation for deactivating the satellite's solar panels.
 * This class encapsulates the action of deactivation and holds the Satellite (receiver)
 * that will perform the action.
 */
public class DeactivatePanelsCommand implements Command {
    private final Satellite satellite;

    /**
     * Constructor for the DeactivatePanelsCommand.
     * @param satellite The Satellite object that will be commanded (the Receiver).
     */
    public DeactivatePanelsCommand(Satellite satellite) {
        this.satellite = satellite;
    }

    /**
     * Executes the command by calling the 'deactivatePanels' method on the satellite object.
     */
    @Override
    public void execute() {
        satellite.deactivatePanels();
    }
}
