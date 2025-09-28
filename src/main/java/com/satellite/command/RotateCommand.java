package com.satellite.command;

import com.satellite.Satellite;

/**
 * A concrete command implementation for rotating the satellite.
 * This class encapsulates the action of rotation and binds the Satellite (receiver)
 * with the necessary parameters (the direction) to perform the action.
 */
public class RotateCommand implements Command {
    private final Satellite satellite;
    private final String direction;

    /**
     * Constructor for the RotateCommand.
     * @param satellite The Satellite object that will be commanded (the Receiver).
     * @param direction The target orientation for the satellite.
     */
    public RotateCommand(Satellite satellite, String direction) {
        this.satellite = satellite;
        this.direction = direction;
    }

    /**
     * Executes the command by calling the 'rotate' method on the satellite object,
     * passing the direction that was provided during the creation of this command.
     */
    @Override
    public void execute() {
        satellite.rotate(direction);
    }
}
