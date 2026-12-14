package com.joyfe.dealership;

import com.joyfe.dealership.repository.CarRepository;
import com.joyfe.dealership.repository.DealershipRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// Carga los datos iniciales de ejemplo al arrancar la aplicación.
@Component
public class DataLoader implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final DealershipRepository dealerships;
    private final CarRepository cars;

    public DataLoader(DealershipRepository dealerships, CarRepository cars) {
        this.dealerships = dealerships;
        this.cars = cars;
    }

    @Override
    public void run(ApplicationArguments args) {
        SampleData.load(dealerships, cars);
        log.info("Datos de ejemplo cargados: {} concesionarios y {} coches", dealerships.count(), cars.count());
    }
}
