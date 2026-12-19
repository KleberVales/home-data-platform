
package com.kvales.temperature.adapter.out.persistence;

import com.kvales.temperature.domain.model.Temperature;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "temperatures")
public class TemperatureJpaEntity {

    @Id
    private UUID id;

    @Column(nullable = false, length = 100)
    private String sensorId;

    @Column(nullable = false, length = 100)
    private String location;

    @Column(nullable = false, precision = 6, scale = 2)
    private BigDecimal temperature;

    @Column(nullable = false)
    private Instant measuredAt;

    protected TemperatureJpaEntity() {
    }

    public TemperatureJpaEntity(
            UUID id,
            String sensorId,
            String location,
            BigDecimal temperature,
            Instant measuredAt
    ) {
        this.id = id;
        this.sensorId = sensorId;
        this.location = location;
        this.temperature = temperature;
        this.measuredAt = measuredAt;
    }

    public static TemperatureJpaEntity fromDomain(Temperature temperature) {
        return new TemperatureJpaEntity(
                temperature.id(),
                temperature.sensorId(),
                temperature.location(),
                temperature.temperature(),
                temperature.measuredAt()
        );
    }

    public Temperature toDomain() {
        return new Temperature(
                id,
                sensorId,
                location,
                temperature,
                measuredAt
        );
    }
}
