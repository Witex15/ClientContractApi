package com.example.clientcontracapi.repository;

import com.example.clientcontracapi.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
