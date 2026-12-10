package com.allada.airwatch.ingestion.uba;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@Component
public class UbaClient {

    private static final int SCOPE_ONE_HOUR_AVERAGE = 2;
    // the path to the endpoint that returns the measures in json format from UBA server
    private static final String MEASURES_PATH = "/measures/json";
    //
    private static final ZoneId UBA_ZONE = ZoneId.of("Europe/Berlin");
    private static final DateTimeFormatter UBA_TIME_FORMAT =  DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"); ;
//    private static final Instant UBA_TIME_FORMAT = DateTimeFormatter;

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

    /**
     * Fetches the raw data from the CLient(UBA)
     * @param stationId of the station
     * @param component the particulate matter
     * @param from the time from
     * @param to the time to
     * @return the data in the form of HAshMap.
     */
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

    /**
     * Converts a UBA timestamp (German local time) to a UTC instant
     * @param ubaTime
     * @return
     */
    public static Instant toUtc(String ubaTime){
        LocalDateTime wallClock = LocalDateTime.parse(ubaTime, UBA_TIME_FORMAT);
        ZonedDateTime inHamburg = wallClock.atZone(UBA_ZONE);

        return inHamburg.toInstant();
    }

}