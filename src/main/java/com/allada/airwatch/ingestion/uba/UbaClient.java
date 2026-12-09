package com.allada.airwatch.ingestion.uba;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Map;

@Component
public class UbaClient {

    private static final int SCOPE_ONE_HOUR_AVERAGE = 2;
    private static final String MEASURES_PATH = "/measures/json";

    private final RestClient restClient;

    public UbaClient(RestClient.Builder builder,
                     @Value("${airwatch.uba.base-url}") String baseUrl) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofSeconds(5));
        requestFactory.setReadTimeout(Duration.ofSeconds(20));

        this.restClient = builder
                .baseUrl(baseUrl)
                .requestFactory(requestFactory)
                .build();
    }

    public Map<String, Object> fetchRaw(String stationId, UbaComponent component,
                                        LocalDate from, LocalDate to) {

        Map<String, Object> body = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(MEASURES_PATH)
                        .queryParam("station", stationId)
                        .queryParam("component", component.ubaId())
                        .queryParam("date_from", from)
                        .queryParam("date_to", to)
                        .queryParam("time_from", 1)
                        .queryParam("time_to", 24)
                        .queryParam("scope", SCOPE_ONE_HOUR_AVERAGE)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {});
        return body;
    }
}