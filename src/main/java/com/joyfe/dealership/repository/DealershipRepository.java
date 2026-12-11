package com.joyfe.dealership.repository;

import com.joyfe.dealership.model.Dealership;

public interface DealershipRepository extends Repository<Dealership, Long> {

    Long nextId();

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
}
