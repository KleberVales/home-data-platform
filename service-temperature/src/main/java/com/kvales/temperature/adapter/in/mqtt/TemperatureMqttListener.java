
package com.kvales.temperature.adapter.in.mqtt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kvales.temperature.application.port.in.CreateTemperatureUseCase;

import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;

@Component
public class TemperatureMqttListener {

    private final CreateTemperatureUseCase createTemperatureUseCase;
    private final ObjectMapper objectMapper;

    public TemperatureMqttListener(
            CreateTemperatureUseCase createTemperatureUseCase,
            ObjectMapper objectMapper
    ) {
        this.createTemperatureUseCase = createTemperatureUseCase;
        this.objectMapper = objectMapper;
    }

    @ServiceActivator(inputChannel = "mqttInputChannel")
    public void listen(Message<String> message) {

        try {
            TemperatureMessage temperatureMessage =
                    objectMapper.readValue(
                            message.getPayload(),
                            TemperatureMessage.class
                    );

            createTemperatureUseCase.create(
                    temperatureMessage.sensorId(),
                    temperatureMessage.location(),
                    temperatureMessage.temperature(),
                    temperatureMessage.measuredAt()
            );

        } catch (Exception exception) {
            throw new IllegalArgumentException(
                    "Failed to process MQTT temperature message",
                    exception
            );
        }
    }

    public record TemperatureMessage(
            String sensorId,
            String location,
            BigDecimal temperature,
            Instant measuredAt
    ) {
    }
}
