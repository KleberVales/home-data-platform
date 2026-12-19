
package com.kvales.temperature.application.service;

import com.kvales.temperature.application.port.in.CreateTemperatureUseCase;
import com.kvales.temperature.application.port.out.TemperatureRepositoryPort;
import com.kvales.temperature.domain.model.Temperature;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;

@Service
public class TemperatureService implements CreateTemperatureUseCase {

    private final TemperatureRepositoryPort temperatureRepositoryPort;

    public TemperatureService(
            TemperatureRepositoryPort temperatureRepositoryPort
    ) {
        this.temperatureRepositoryPort = temperatureRepositoryPort;
    }

    @Override
    public Temperature create(
            String sensorId,
            String location,
            BigDecimal temperature,
            Instant measuredAt
    ) {
        Temperature newTemperature = Temperature.create(
                sensorId,
                location,
                temperature,
                measuredAt
        );

        return temperatureRepositoryPort.save(newTemperature);
    }
}
