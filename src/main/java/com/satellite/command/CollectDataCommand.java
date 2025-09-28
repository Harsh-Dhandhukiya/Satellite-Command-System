package com.satellite.command;

import com.satellite.Satellite;

/**
 * A concrete command implementation for collecting data from the satellite.
 * This class encapsulates the action of data collection. It holds the Satellite (receiver)
 * that will perform the action, which is state-dependent (it only works if solar panels are active).
 */
public class CollectDataCommand implements Command {
    private final Satellite satellite;

    /**
     * Constructor for the CollectDataCommand.
     * @param satellite The Satellite object that will be commanded (the Receiver).
     */
    public CollectDataCommand(Satellite satellite) {
        this.satellite = satellite;
    }

    /**
     * Executes the command by calling the 'collectData' method on the satellite object.
     * The success of this operation depends on the satellite's internal state (solar panel status).
     */
    @Override
    public void execute() {
        satellite.collectData();
    }
}
