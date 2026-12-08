package com.allada.airwatch.ingestion.uba;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UbaComponentTest {
    @Test
    public void testPm25HasCorrectIdAndName(){
        assertEquals(9, UbaComponent.PM2_5.ubaId());
        assertEquals("PM2_5", UbaComponent.PM2_5.name());
    }

    @Test
    void allComponentsUseMicrogramsPerCubicMetre() {
        for (UbaComponent component : UbaComponent.values()) {
            assertEquals("µg/m³", component.unit());
        }
    }

    @Test
    void thereAreExactlyFourComponents() {
        assertEquals(4, UbaComponent.values().length);
    }

}