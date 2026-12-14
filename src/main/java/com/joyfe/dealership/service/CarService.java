package com.joyfe.dealership.service;

import com.joyfe.dealership.dto.CarRequest;
import com.joyfe.dealership.dto.CarResponse;
import com.joyfe.dealership.exception.CarNotFoundException;
import com.joyfe.dealership.exception.DealershipNotFoundException;
import com.joyfe.dealership.exception.InvalidCarDataException;
import com.joyfe.dealership.mapper.CarMapper;
import com.joyfe.dealership.model.Car;
import com.joyfe.dealership.model.Dealership;
import com.joyfe.dealership.model.FuelType;
import com.joyfe.dealership.repository.CarRepository;
import com.joyfe.dealership.repository.DealershipRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica de negocio y validaciones manuales de coches: sin Bean Validation.
@Service
public class CarService {

    private static final Logger log = LoggerFactory.getLogger(CarService.class);

    private final CarRepository carRepository;
    private final DealershipRepository dealershipRepository;
    private final CarMapper carMapper;

    public CarService(CarRepository carRepository,
                      DealershipRepository dealershipRepository,
                      CarMapper carMapper) {
        this.carRepository = carRepository;
        this.dealershipRepository = dealershipRepository;
        this.carMapper = carMapper;
    }

    public List<CarResponse> findAll(FuelType fuelType) {
        return carRepository.findAll().stream()
                .filter(car -> fuelType == null || car.fuelType() == fuelType)
                .map(this::toResponse)
                .toList();
    }

    public CarResponse findById(Long id) {
        return toResponse(getCar(id));
    }

    public CarResponse create(CarRequest request) {
        Dealership dealership = getDealership(request.dealershipId());

        if (request.model() == null || request.model().isBlank()) {
            throw new InvalidCarDataException("El modelo del coche es obligatorio");
        }
        if (request.price() <= 0) {
            throw new InvalidCarDataException("El precio del coche debe ser mayor que 0");
        }
        if (request.year() < 1950 || request.year() > 2027) {
            throw new InvalidCarDataException("El año del coche debe estar entre 1950 y 2027");
        }

        Car saved = carRepository.save(carMapper.toEntity(carRepository.nextId(), request));
        log.info("Alta de coche {} en concesionario {}", saved.model(), dealership.name());
        return carMapper.toResponse(saved, dealership);
    }

    public void delete(Long id) {
        if (!carRepository.deleteById(id)) {
            throw new CarNotFoundException(id);
        }
        log.info("Baja de coche: {}", id);
    }

    private Car getCar(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new CarNotFoundException(id));
    }

    private Dealership getDealership(Long dealershipId) {
        return dealershipRepository.findById(dealershipId)
                .orElseThrow(() -> new DealershipNotFoundException(dealershipId));
    }

    private CarResponse toResponse(Car car) {
        Dealership dealership = getDealership(car.dealershipId());
        return carMapper.toResponse(car, dealership);
    }
}
