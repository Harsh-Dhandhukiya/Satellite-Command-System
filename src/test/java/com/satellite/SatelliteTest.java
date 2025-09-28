package com.satellite;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the Satellite class.
 */
public class SatelliteTest {

    private Satellite satellite;

    @BeforeEach
    void setUp() {
        // This method runs before each test, ensuring a fresh satellite instance.
        satellite = new Satellite();
    }

    @Test
    @DisplayName("Satellite should initialize with the correct default state.")
    void testInitialState() {
        String expectedStatus = "Orientation: North, Solar Panels: Inactive, Data Collected: 0";
        assertEquals(expectedStatus, satellite.getStatus(), "Initial satellite state should be correct.");
    }
}
