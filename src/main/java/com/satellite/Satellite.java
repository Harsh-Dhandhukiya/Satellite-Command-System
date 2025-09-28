package com.satellite;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * The Satellite class is the "Receiver" in the Command design pattern.
 * It holds the state of the satellite and contains the core business logic
 * to perform actions that modify this state.
 */
public class Satellite {
    private static final Logger logger = LogManager.getLogger(Satellite.class);

    private String orientation;
    private String solarPanels;
    private int dataCollected;

    /**
     * Constructor initializes the satellite to its default state as specified
     * in the project requirements.
     */
    public Satellite() {
        this.orientation = "North";
        this.solarPanels = "Inactive";
        this.dataCollected = 0;
        logger.info("Satellite initialized. Current state: " + getStatus());
    }

    /**
     * Rotates the satellite to the specified direction.
     * @param direction The new orientation (e.g., "South", "East").
     */
    public void rotate(String direction) {
        this.orientation = direction;
        logger.info("Orientation set to " + direction);
    }

    /**
     * Activates the satellite's solar panels.
     */
    public void activatePanels() {
        this.solarPanels = "Active";
        logger.info("Solar panels set to Active");
    }

    /**
     * Deactivates the satellite's solar panels.
     */
    public void deactivatePanels() {
        this.solarPanels = "Inactive";
        logger.info("Solar panels set to Inactive");
    }

    /**
     * Collects data, but only if the solar panels are active.
     * This method contains a key business rule of the system.
     */
    public void collectData() {
        if ("Active".equals(this.solarPanels)) {
            this.dataCollected += 10;
            logger.info("Data collected. Total units: " + this.dataCollected);
        } else {
            logger.warn("Data collection failed. Solar panels are Inactive.");
        }
    }

    /**
     * Returns a string summarizing the current state of the satellite.
     * @return A formatted string with the current status.
     */
    public String getStatus() {
        return String.format("Orientation: %s, Solar Panels: %s, Data Collected: %d",
                orientation, solarPanels, dataCollected);
    }
}
