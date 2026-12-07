CREATE TABLE station (
                         id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                         source       VARCHAR(32)  NOT NULL,
                         external_id  VARCHAR(64)  NOT NULL,
                         code         VARCHAR(32),
                         name         VARCHAR(255) NOT NULL,
                         setting      VARCHAR(64),
                         station_type VARCHAR(64),
                         CONSTRAINT uq_station_source_external UNIQUE (source, external_id)
);

CREATE TABLE measurement (
                             id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                             station_id   BIGINT           NOT NULL REFERENCES station (id),
                             component    VARCHAR(16)      NOT NULL,
                             value        DOUBLE PRECISION NOT NULL,
                             unit         VARCHAR(16)      NOT NULL,
                             measured_at  TIMESTAMPTZ      NOT NULL,
                             fetched_at   TIMESTAMPTZ      NOT NULL DEFAULT now(),
                             CONSTRAINT chk_measurement_component CHECK (component IN ('PM10', 'PM2_5', 'NO2', 'O3')),
                             CONSTRAINT uq_measurement_station_component_time UNIQUE (station_id, component, measured_at)
);