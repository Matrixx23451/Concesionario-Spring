package com.joyfe.dealership;

import com.joyfe.dealership.model.Car;
import com.joyfe.dealership.model.Dealership;
import com.joyfe.dealership.model.DealershipType;
import com.joyfe.dealership.model.FuelType;
import com.joyfe.dealership.repository.CarRepository;
import com.joyfe.dealership.repository.DealershipRepository;

import java.time.LocalDate;

public final class SampleData {

    private SampleData() {
    }

    public static void load(DealershipRepository dealerships, CarRepository cars) {
        Dealership d1 = dealerships.save(new Dealership(
                dealerships.nextId(), "AutoMadrid Sur", "Madrid", 2005, DealershipType.OFFICIAL, true));
        Dealership d2 = dealerships.save(new Dealership(
                dealerships.nextId(), "Motor Barcelona", "Barcelona", 2012, DealershipType.MULTIBRAND, true));
        Dealership d3 = dealerships.save(new Dealership(
                dealerships.nextId(), "Volt Sevilla", "Sevilla", 2020, DealershipType.ELECTRIC, false));
        Dealership d4 = dealerships.save(new Dealership(
                dealerships.nextId(), "Prestige Marbella", "Marbella", 2015, DealershipType.LUXURY, true));
        // Concesionario 5 sin coches asociados para poder probar el borrado 204
        dealerships.save(new Dealership(
                dealerships.nextId(), "Motor Valencia", "Valencia", 2018, DealershipType.MULTIBRAND, false));

        cars.save(new Car(cars.nextId(), "Toyota Corolla", FuelType.HYBRID, 26500.0, 2024, LocalDate.of(2024, 3, 15), d1.id()));
        cars.save(new Car(cars.nextId(), "Seat León", FuelType.GASOLINE, 22900.0, 2023, LocalDate.of(2023, 7, 10), d1.id()));
        cars.save(new Car(cars.nextId(), "Volkswagen Golf", FuelType.DIESEL, 28400.0, 2024, LocalDate.of(2024, 1, 20), d1.id()));

        cars.save(new Car(cars.nextId(), "Hyundai Tucson", FuelType.HYBRID, 33900.0, 2024, LocalDate.of(2024, 5, 5), d2.id()));
        cars.save(new Car(cars.nextId(), "Peugeot 208", FuelType.GASOLINE, 19800.0, 2023, LocalDate.of(2023, 11, 2), d2.id()));

        cars.save(new Car(cars.nextId(), "Tesla Model 3", FuelType.ELECTRIC, 41990.0, 2025, LocalDate.of(2025, 2, 18), d3.id()));
        cars.save(new Car(cars.nextId(), "BYD Dolphin", FuelType.ELECTRIC, 31500.0, 2024, LocalDate.of(2024, 9, 12), d3.id()));

        cars.save(new Car(cars.nextId(), "Porsche Taycan", FuelType.ELECTRIC, 105000.0, 2025, LocalDate.of(2025, 4, 1), d4.id()));
    }
}
