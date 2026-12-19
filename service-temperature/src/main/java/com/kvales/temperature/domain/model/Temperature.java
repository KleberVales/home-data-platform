package com.kvales.temperature.domain.model;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public record Temperature(
        UUID id,
        String sensorId,
        String location,
        BigDecimal temperature,
        Instant measuredAt
) {

    public Temperature {
        Objects.requireNonNull(id, "Id cannot be null");
        Objects.requireNonNull(sensorId, "Sensor ID cannot be null");
        Objects.requireNonNull(location, "Location cannot be null");
        Objects.requireNonNull(temperature, "Temperature cannot be null");
        Objects.requireNonNull(measuredAt, "Measured at cannot be null");

        if (sensorId.isBlank()) {
            throw new IllegalArgumentException("Sensor ID cannot be blank");
        }

        if (location.isBlank()) {
            throw new IllegalArgumentException("Location cannot be blank");
        }
    }

    public static Temperature create(
            String sensorId,
            String location,
            BigDecimal temperature,
            Instant measuredAt
    ) {
        return new Temperature(
                UUID.randomUUID(),
                sensorId,
                location,
                temperature,
                measuredAt
        );
    }
}
