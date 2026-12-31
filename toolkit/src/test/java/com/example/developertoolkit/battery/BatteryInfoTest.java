package com.example.developertoolkit.battery;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class BatteryInfoTest {
    @Test public void calculatesFullBattery() {
        assertEquals(100, BatteryInfo.calculatePercentage(100, 100));
    }

    @Test public void calculatesHalfBattery() {
        assertEquals(50, BatteryInfo.calculatePercentage(50, 100));
    }

    @Test public void roundsPercentage() {
        assertEquals(67, BatteryInfo.calculatePercentage(2, 3));
    }

    @Test public void clampsAboveScale() {
        assertEquals(100, BatteryInfo.calculatePercentage(120, 100));
    }

    @Test public void returnsMinusOneForInvalidValues() {
        assertEquals(-1, BatteryInfo.calculatePercentage(-1, 100));
        assertEquals(-1, BatteryInfo.calculatePercentage(10, 0));
    }
}
