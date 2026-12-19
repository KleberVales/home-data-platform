
package com.kvales.temperature.adapter.out.persistence;

import com.kvales.temperature.application.port.out.TemperatureRepositoryPort;
import com.kvales.temperature.domain.model.Temperature;

import org.springframework.stereotype.Component;

@Component
public class TemperaturePersistenceAdapter
        implements TemperatureRepositoryPort {

    private final SpringDataTemperatureRepository repository;

    public TemperaturePersistenceAdapter(
            SpringDataTemperatureRepository repository
    ) {
        this.repository = repository;
    }

    @Override
    public Temperature save(Temperature temperature) {

        TemperatureJpaEntity entity =
                TemperatureJpaEntity.fromDomain(temperature);

        TemperatureJpaEntity savedEntity = repository.save(entity);

        return savedEntity.toDomain();
    }
}
