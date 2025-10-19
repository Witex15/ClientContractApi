package com.example.clientcontracapi.repository;

import com.example.clientcontracapi.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
