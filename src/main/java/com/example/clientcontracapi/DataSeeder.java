package com.example.clientcontracapi;

import com.example.clientcontracapi.model.*;
import com.example.clientcontracapi.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {
    @Autowired
    private CompanyRepository companyRepository;
    @Autowired
    private PersonRepository personRepository;
    @Autowired
    private ContractRepository contractRepository;

    @Override
    public void run(String... args) {
        // Clear existing data
        contractRepository.deleteAll();
        companyRepository.deleteAll();
        personRepository.deleteAll();

        // --- Companies ---
        Company migros = new Company();
        migros.setName("Migros AG");
        migros.setPhone("+41 44 123 45 67");
        migros.setEmail("info@migros.ch");
        migros.setCompanyIdentifier("CHE123456789");
        companyRepository.save(migros);

        Company ubs = new Company();
        ubs.setName("UBS Group AG");
        ubs.setPhone("+41 44 234 56 78");
        ubs.setEmail("contact@ubs.com");
        ubs.setCompanyIdentifier("CHE987654321");
        companyRepository.save(ubs);

        Company swisscom = new Company();
        swisscom.setName("Swisscom AG");
        swisscom.setPhone("+41 58 221 11 11");
        swisscom.setEmail("info@swisscom.ch");
        swisscom.setCompanyIdentifier("CHE112233445");
        companyRepository.save(swisscom);

        Company novartis = new Company();
        novartis.setName("Novartis AG");
        novartis.setPhone("+41 61 324 11 11");
        novartis.setEmail("contact@novartis.com");
        novartis.setCompanyIdentifier("CHE556677889");
        companyRepository.save(novartis);

        // --- Persons ---
        Person hans = new Person();
        hans.setName("Hans Meier");
        hans.setPhone("+41 79 123 45 67");
        hans.setEmail("hans.meier@gmail.com");
        hans.setBirthdate(LocalDate.of(1980, 5, 12));
        personRepository.save(hans);

        Person laura = new Person();
        laura.setName("Laura Müller");
        laura.setPhone("+41 76 234 56 78");
        laura.setEmail("laura.mueller@bluewin.ch");
        laura.setBirthdate(LocalDate.of(1992, 11, 3));
        personRepository.save(laura);

        Person simon = new Person();
        simon.setName("Simon Keller");
        simon.setPhone("+41 78 345 67 89");
        simon.setEmail("simon.keller@outlook.com");
        simon.setBirthdate(LocalDate.of(1985, 2, 20));
        personRepository.save(simon);

        Person julia = new Person();
        julia.setName("Julia Baumann");
        julia.setPhone("+41 77 456 78 90");
        julia.setEmail("julia.baumann@gmail.com");
        julia.setBirthdate(LocalDate.of(1990, 8, 15));
        personRepository.save(julia);

        // --- Contracts ---
        // Migros contracts
        Contract migrosActive = new Contract();
        migrosActive.setClient(migros);
        migrosActive.setStartDate(LocalDate.of(2025, 1, 1));
        migrosActive.setEndDate(LocalDate.of(2026, 1, 1));
        migrosActive.setCostAmount(new BigDecimal("120000.00"));
        migrosActive.setUpdateDate(LocalDate.now());
        contractRepository.save(migrosActive);

        Contract migrosExpired = new Contract();
        migrosExpired.setClient(migros);
        migrosExpired.setStartDate(LocalDate.of(2023, 1, 1));
        migrosExpired.setEndDate(LocalDate.of(2024, 1, 1));
        migrosExpired.setCostAmount(new BigDecimal("100000.00"));
        migrosExpired.setUpdateDate(LocalDate.now());
        contractRepository.save(migrosExpired);

        // UBS contracts
        Contract ubsActive = new Contract();
        ubsActive.setClient(ubs);
        ubsActive.setStartDate(LocalDate.of(2025, 6, 1));
        ubsActive.setEndDate(LocalDate.of(2027, 6, 1));
        ubsActive.setCostAmount(new BigDecimal("250000.00"));
        ubsActive.setUpdateDate(LocalDate.now());
        contractRepository.save(ubsActive);

        Contract ubsFuture = new Contract();
        ubsFuture.setClient(ubs);
        ubsFuture.setStartDate(LocalDate.of(2026, 7, 1));
        ubsFuture.setEndDate(LocalDate.of(2028, 7, 1));
        ubsFuture.setCostAmount(new BigDecimal("300000.00"));
        ubsFuture.setUpdateDate(LocalDate.now());
        contractRepository.save(ubsFuture);

        // Swisscom contracts
        Contract swisscomActive = new Contract();
        swisscomActive.setClient(swisscom);
        swisscomActive.setStartDate(LocalDate.of(2025, 3, 1));
        swisscomActive.setEndDate(LocalDate.of(2026, 3, 1));
        swisscomActive.setCostAmount(new BigDecimal("180000.00"));
        swisscomActive.setUpdateDate(LocalDate.now());
        contractRepository.save(swisscomActive);

        Contract swisscomExpired = new Contract();
        swisscomExpired.setClient(swisscom);
        swisscomExpired.setStartDate(LocalDate.of(2022, 3, 1));
        swisscomExpired.setEndDate(LocalDate.of(2023, 3, 1));
        swisscomExpired.setCostAmount(new BigDecimal("160000.00"));
        swisscomExpired.setUpdateDate(LocalDate.now());
        contractRepository.save(swisscomExpired);

        // Novartis contracts
        Contract novartisActive = new Contract();
        novartisActive.setClient(novartis);
        novartisActive.setStartDate(LocalDate.of(2025, 10, 1));
        novartisActive.setEndDate(LocalDate.of(2026, 10, 1));
        novartisActive.setCostAmount(new BigDecimal("210000.00"));
        novartisActive.setUpdateDate(LocalDate.now());
        contractRepository.save(novartisActive);

        Contract novartisExpired = new Contract();
        novartisExpired.setClient(novartis);
        novartisExpired.setStartDate(LocalDate.of(2023, 10, 1));
        novartisExpired.setEndDate(LocalDate.of(2024, 10, 1));
        novartisExpired.setCostAmount(new BigDecimal("200000.00"));
        novartisExpired.setUpdateDate(LocalDate.now());
        contractRepository.save(novartisExpired);

        // Hans contracts
        Contract hansActive = new Contract();
        hansActive.setClient(hans);
        hansActive.setStartDate(LocalDate.of(2025, 5, 1));
        hansActive.setEndDate(LocalDate.of(2026, 5, 1));
        hansActive.setCostAmount(new BigDecimal("15000.00"));
        hansActive.setUpdateDate(LocalDate.now());
        contractRepository.save(hansActive);

        Contract hansExpired = new Contract();
        hansExpired.setClient(hans);
        hansExpired.setStartDate(LocalDate.of(2022, 3, 15));
        hansExpired.setEndDate(LocalDate.of(2024, 3, 15));
        hansExpired.setCostAmount(new BigDecimal("12000.00"));
        hansExpired.setUpdateDate(LocalDate.now());
        contractRepository.save(hansExpired);

        // Laura contracts
        Contract lauraActive = new Contract();
        lauraActive.setClient(laura);
        lauraActive.setStartDate(LocalDate.of(2025, 7, 1));
        lauraActive.setEndDate(LocalDate.of(2026, 7, 1));
        lauraActive.setCostAmount(new BigDecimal("8000.00"));
        lauraActive.setUpdateDate(LocalDate.now());
        contractRepository.save(lauraActive);

        Contract lauraExpired = new Contract();
        lauraExpired.setClient(laura);
        lauraExpired.setStartDate(LocalDate.of(2023, 7, 1));
        lauraExpired.setEndDate(LocalDate.of(2024, 7, 1));
        lauraExpired.setCostAmount(new BigDecimal("7000.00"));
        lauraExpired.setUpdateDate(LocalDate.now());
        contractRepository.save(lauraExpired);

        // Simon contracts
        Contract simonActive = new Contract();
        simonActive.setClient(simon);
        simonActive.setStartDate(LocalDate.of(2025, 9, 1));
        simonActive.setEndDate(LocalDate.of(2026, 9, 1));
        simonActive.setCostAmount(new BigDecimal("9500.00"));
        simonActive.setUpdateDate(LocalDate.now());
        contractRepository.save(simonActive);

        Contract simonExpired = new Contract();
        simonExpired.setClient(simon);
        simonExpired.setStartDate(LocalDate.of(2022, 9, 1));
        simonExpired.setEndDate(LocalDate.of(2023, 9, 1));
        simonExpired.setCostAmount(new BigDecimal("9000.00"));
        simonExpired.setUpdateDate(LocalDate.now());
        contractRepository.save(simonExpired);

        // Julia contracts
        Contract juliaActive = new Contract();
        juliaActive.setClient(julia);
        juliaActive.setStartDate(LocalDate.of(2025, 11, 1));
        juliaActive.setEndDate(LocalDate.of(2026, 11, 1));
        juliaActive.setCostAmount(new BigDecimal("11000.00"));
        juliaActive.setUpdateDate(LocalDate.now());
        contractRepository.save(juliaActive);

        Contract juliaExpired = new Contract();
        juliaExpired.setClient(julia);
        juliaExpired.setStartDate(LocalDate.of(2023, 11, 1));
        juliaExpired.setEndDate(LocalDate.of(2024, 11, 1));
        juliaExpired.setCostAmount(new BigDecimal("10000.00"));
        juliaExpired.setUpdateDate(LocalDate.now());
        contractRepository.save(juliaExpired);
    }
}
