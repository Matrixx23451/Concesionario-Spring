package com.joyfe.dealership.repository;

import com.joyfe.dealership.model.Dealership;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Singleton compartido entre hilos: ConcurrentHashMap y AtomicLong evitan condiciones de carrera.
@Repository
public class InMemoryDealershipRepository implements DealershipRepository {

    private final Map<Long, Dealership> dealerships = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public Long nextId() {
        return sequence.incrementAndGet(); // Incrementa y devuelve el siguiente id de forma atómica
    }

    @Override
    public Dealership save(Dealership dealership) {
        dealerships.put(dealership.id(), dealership);
        return dealership;
    }

    @Override
    public Optional<Dealership> findById(Long id) {
        return Optional.ofNullable(dealerships.get(id));
    }

    // ConcurrentHashMap no garantiza orden de inserción: ordenamos por id para dar siempre el mismo orden
    @Override
    public List<Dealership> findAll() {
        return dealerships.values().stream()
                .sorted(Comparator.comparing(Dealership::id))
                .toList();
    }

    @Override
    public boolean deleteById(Long id) {
        return dealerships.remove(id) != null;
    }

    @Override
    public int count() {
        return dealerships.size();
    }

    @Override
    public boolean existsByNameIgnoreCase(String name) {
        return dealerships.values().stream()
                .anyMatch(d -> d.name().equalsIgnoreCase(name));
    }

    @Override
    public boolean existsByNameIgnoreCaseAndIdNot(String name, Long id) {
        return dealerships.values().stream()
                .anyMatch(d -> !d.id().equals(id) && d.name().equalsIgnoreCase(name));
    }
}
