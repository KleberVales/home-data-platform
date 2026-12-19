# Proposed architecture

The core idea of ​​hexagonal architecture is that the domain and business rules should not depend on frameworks, databases, or external communication mechanisms.

<img width="808" height="502" alt="Screenshot from 2026-12-19 09-58-18" src="https://github.com/user-attachments/assets/65ea1140-e92f-4a49-b578-67563e7f6d57" />

We will have three main parts:

1. Domain: business rules and entities.
2. Application: use cases and ports (interfaces).
3. Adapters: input and output implementations.

# Communication flow

Imagine that an IoT sensor sends a temperature of 26.5 °C.

<img width="558" height="468" alt="Screenshot from 2026-12-19 10-06-44" src="https://github.com/user-attachments/assets/bffaadc2-61a3-4bc4-a165-3c87a1c5b2b9" />

The important point: TemperatureService knows the TemperatureRepositoryPort interface, but it has no knowledge of PostgreSQL, Hibernate, or Spring Data JPA.

