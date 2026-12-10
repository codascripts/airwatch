package com.allada.airwatch.ingestion.uba;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class UbaClientTimeTest {
    @Test
    void winterTimeIsOneHourAheadOfUtc() {
        Instant result = UbaClient.toUtc("2026-12-08 00:00:00");
        assertEquals(Instant.parse("2026-12-07T23:00:00Z"), result);
    }

    @Test
    void summerTimeIsTwoHoursAheadOfUtc() {
        Instant result = UbaClient.toUtc("2026-07-01 12:00:00");
        assertEquals(Instant.parse("2026-07-01T10:00:00Z"), result);
    }
}