package com.allada.airwatch.ingestion.uba;

import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class UbaClientExplorationTest {

    @Test
    void fetchesRealDataForStresemannstrasse() {
        UbaClient client = new UbaClient(RestClient.builder(),
                "https://luftdaten.umweltbundesamt.de/api-proxy");
        LocalDate today = LocalDate.now(ZoneId.of("Europe/Berlin"));

        Map<String, Object> body = client.fetchRaw("802", UbaComponent.PM2_5, today.minusDays(1), today);

        System.out.println(body.get("data"));
        assertNotNull(body.get("data"));
    }
}