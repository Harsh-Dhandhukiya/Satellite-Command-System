package com.satellite.command;

import com.satellite.Satellite;

/**
 * A concrete command implementation for activating the satellite's solar panels.
 * This class encapsulates the action of activation and holds the Satellite (receiver)
 * that will perform the action.
 */
public class ActivatePanelsCommand implements Command {
    private final Satellite satellite;

    /**
     * Constructor for the ActivatePanelsCommand.
     * @param satellite The Satellite object that will be commanded (the Receiver).
     */
    public ActivatePanelsCommand(Satellite satellite) {
        this.satellite = satellite;
    }

    /**
     * Executes the command by calling the 'activatePanels' method on the satellite object.
     */
    @Override
    public void execute() {
        satellite.activatePanels();
    }
}
