package com.joyfe.dealership.repository;

import com.joyfe.dealership.model.Car;

import java.util.List;

public interface CarRepository extends Repository<Car, Long> {

    Long nextId();

    List<Car> findByDealershipId(Long dealershipId);

    boolean existsByDealershipId(Long dealershipId);
}
