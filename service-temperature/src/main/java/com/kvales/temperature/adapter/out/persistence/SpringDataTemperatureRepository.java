
package com.kvales.temperature.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataTemperatureRepository
        extends JpaRepository<TemperatureJpaEntity, UUID> {
}
