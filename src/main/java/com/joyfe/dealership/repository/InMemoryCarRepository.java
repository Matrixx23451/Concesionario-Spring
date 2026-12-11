package com.joyfe.dealership.repository;

import com.joyfe.dealership.model.Car;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryCarRepository implements CarRepository {

    private final Map<Long, Car> cars = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public Car save(Car car) {
        cars.put(car.id(), car);
        return car;
    }

    @Override
    public Optional<Car> findById(Long id) {
        return Optional.ofNullable(cars.get(id));
    }

    @Override
    public List<Car> findAll() {
        return cars.values().stream()
                .sorted(Comparator.comparing(Car::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return cars.remove(id) != null;
    }

    @Override
    public int count() {
        return cars.size();
    }

    @Override
    public List<Car> findByDealershipId(Long dealershipId) {
        return findAll().stream()
                .filter(car -> car.dealershipId().equals(dealershipId))
                .toList();
    }

    @Override
    public boolean existsByDealershipId(Long dealershipId) {
        return cars.values().stream()
                .anyMatch(car -> car.dealershipId().equals(dealershipId));
    }
}
