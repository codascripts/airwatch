package com.allada.airwatch.ingestion.uba;
import java.time.Instant;

// No 'get' in front. Java creates it for u thats the thing about a record
// it creates the constructor and get methods for the parameters
public record HourlyValue(Instant measuredAt, double value) {
}
