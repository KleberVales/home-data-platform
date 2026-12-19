
package com.kvales.temperature.application.port.out;

import com.kvales.temperature.domain.model.Temperature;

public interface TemperatureRepositoryPort {

    Temperature save(Temperature temperature);
}
