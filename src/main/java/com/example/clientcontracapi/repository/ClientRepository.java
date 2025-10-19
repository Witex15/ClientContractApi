package com.example.clientcontracapi.repository;

import com.example.clientcontracapi.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}

