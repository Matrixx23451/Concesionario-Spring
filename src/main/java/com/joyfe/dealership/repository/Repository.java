package com.joyfe.dealership.repository;

import java.util.List;
import java.util.Optional;

// Contrato genérico de persistencia; findById devuelve Optional para evitar null.
public interface Repository<T, ID> {

    T save(T item);

    Optional<T> findById(ID id);

    List<T> findAll();

    boolean deleteById(ID id);

    int count();
}
