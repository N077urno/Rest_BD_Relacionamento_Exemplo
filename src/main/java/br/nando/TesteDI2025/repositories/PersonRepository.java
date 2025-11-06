package br.nando.TesteDI2025.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import br.nando.TesteDI2025.model.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {

}
