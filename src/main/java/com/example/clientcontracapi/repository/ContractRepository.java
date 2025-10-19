package com.example.clientcontracapi.repository;

import com.example.clientcontracapi.model.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ContractRepository extends JpaRepository<Contract, Long> {
    @Query("SELECT c FROM Contract c WHERE c.client.id = :clientId AND (c.endDate IS NULL OR c.endDate > :date)")
    List<Contract> findByClientIdAndEndDateAfter(@Param("clientId") Long clientId, @Param("date") LocalDate date);

    @Query("SELECT c FROM Contract c WHERE c.client.id = :clientId AND (c.endDate IS NULL OR c.endDate > :date) AND c.updateDate = :updateDate")
    List<Contract> findByClientIdAndEndDateAfterAndUpdateDate(@Param("clientId") Long clientId, @Param("date") LocalDate date, @Param("updateDate") LocalDate updateDate);

    List<Contract> findByClientId(Long clientId);

    @Query("SELECT SUM(c.costAmount) FROM Contract c WHERE c.client.id = :clientId AND (c.endDate IS NULL OR c.endDate > :date)")
    BigDecimal sumActiveContractsCost(@Param("clientId") Long clientId, @Param("date") LocalDate date);
}
