package com.joyfe.dealership.service;

import com.joyfe.dealership.dto.CarResponse;
import com.joyfe.dealership.dto.DealershipRequest;
import com.joyfe.dealership.dto.DealershipResponse;
import com.joyfe.dealership.exception.DealershipAlreadyExistsException;
import com.joyfe.dealership.exception.DealershipHasCarsException;
import com.joyfe.dealership.exception.DealershipNotFoundException;
import com.joyfe.dealership.mapper.CarMapper;
import com.joyfe.dealership.mapper.DealershipMapper;
import com.joyfe.dealership.model.Car;
import com.joyfe.dealership.model.Dealership;
import com.joyfe.dealership.repository.CarRepository;
import com.joyfe.dealership.repository.DealershipRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica de negocio de concesionarios: recibe y devuelve DTOs, sin conocer HTTP.
@Service
public class DealershipService {

    private static final Logger log = LoggerFactory.getLogger(DealershipService.class);

    private final DealershipRepository dealershipRepository;
    private final CarRepository carRepository;
    private final DealershipMapper dealershipMapper;
    private final CarMapper carMapper;

    public DealershipService(DealershipRepository dealershipRepository,
                             CarRepository carRepository,
                             DealershipMapper dealershipMapper,
                             CarMapper carMapper) {
        this.dealershipRepository = dealershipRepository;
        this.carRepository = carRepository;
        this.dealershipMapper = dealershipMapper;
        this.carMapper = carMapper;
    }

    public List<DealershipResponse> findAll() {
        return dealershipRepository.findAll().stream()
                .map(dealershipMapper::toResponse)
                .toList();
    }

    public DealershipResponse findById(Long id) {
        return dealershipMapper.toResponse(getDealership(id));
    }

    public DealershipResponse create(DealershipRequest request) {
        if (dealershipRepository.existsByNameIgnoreCase(request.name())) {
            throw new DealershipAlreadyExistsException(request.name());
        }
        Dealership saved = dealershipRepository.save(
                dealershipMapper.toEntity(dealershipRepository.nextId(), request)
        );
        log.info("Alta de concesionario: {}", saved.name());
        return dealershipMapper.toResponse(saved);
    }

    public DealershipResponse replace(Long id, DealershipRequest request) {
        getDealership(id);
        if (dealershipRepository.existsByNameIgnoreCaseAndIdNot(request.name(), id)) {
            throw new DealershipAlreadyExistsException(request.name());
        }
        Dealership updated = dealershipRepository.save(dealershipMapper.toEntity(id, request));
        log.info("Actualización de concesionario {}: {}", id, updated.name());
        return dealershipMapper.toResponse(updated);
    }

    public void delete(Long id) {
        getDealership(id);
        List<Car> cars = carRepository.findByDealershipId(id);
        if (!cars.isEmpty()) {
            throw new DealershipHasCarsException(id, cars.size());
        }
        dealershipRepository.deleteById(id);
        log.info("Baja de concesionario: {}", id);
    }

    public List<CarResponse> carsOf(Long id) {
        Dealership dealership = getDealership(id);
        return carRepository.findByDealershipId(id).stream()
                .map(car -> carMapper.toResponse(car, dealership))
                .toList();
    }

    private Dealership getDealership(Long id) {
        return dealershipRepository.findById(id)
                .orElseThrow(() -> new DealershipNotFoundException(id));
    }
}
