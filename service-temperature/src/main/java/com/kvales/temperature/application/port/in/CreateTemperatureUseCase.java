package com.kvales.temperature.application.port.in;

import com.kvales.temperature.domain.model.Temperature;

import java.math.BigDecimal;
import java.time.Instant;

public interface CreateTemperatureUseCase {

    Temperature create(
            String sensorId,
            String location,
            BigDecimal temperature,
            Instant measuredAt
    );
}

