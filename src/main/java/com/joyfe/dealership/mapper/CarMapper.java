package com.joyfe.dealership.mapper;

import com.joyfe.dealership.dto.CarRequest;
import com.joyfe.dealership.dto.CarResponse;
import com.joyfe.dealership.model.Car;
import com.joyfe.dealership.model.Dealership;
import org.springframework.stereotype.Component;

// Convierte entre DTOs de coche y el modelo de dominio.
@Component
public class CarMapper {

    public Car toEntity(Long id, CarRequest request) {
        return new Car(
                id,
                request.model(),
                request.fuelType(),
                request.price(),
                request.year(),
                request.registrationDate(),
                request.dealershipId()
        );
    }

    public CarResponse toResponse(Car car, Dealership dealership) {
        return new CarResponse(
                car.id(),
                car.model(),
                car.fuelType(),
                car.price(),
                car.year(),
                car.registrationDate(),
                car.dealershipId(),
                dealership.name()
        );
    }
}
