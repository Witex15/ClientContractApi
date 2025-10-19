package com.example.clientcontracapi.dto;

import com.example.clientcontracapi.validation.ValidContractDates;
import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.validation.constraints.*;

@ValidContractDates
public class ContractDto {
    private Long id;
    @NotNull(message = "Client ID is required")
    private Long clientId;
    private LocalDate startDate;
    private LocalDate endDate;
    @NotNull(message = "Cost amount is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Cost amount must be greater than 0")
    private BigDecimal costAmount;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public BigDecimal getCostAmount() { return costAmount; }
    public void setCostAmount(BigDecimal costAmount) { this.costAmount = costAmount; }
}
