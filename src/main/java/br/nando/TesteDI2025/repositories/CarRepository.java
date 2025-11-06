package br.nando.TesteDI2025.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.nando.TesteDI2025.model.Car;

public interface CarRepository extends JpaRepository<Car, Long> {

}
