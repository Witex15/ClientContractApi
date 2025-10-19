package com.example.clientcontracapi.mapper;

import com.example.clientcontracapi.dto.ContractDto;
import com.example.clientcontracapi.model.Contract;

public class ContractMapper {
    public static ContractDto toDto(Contract contract) {
        if (contract == null) return null;
        ContractDto dto = new ContractDto();
        dto.setId(contract.getId());
        dto.setClientId(contract.getClient() != null ? contract.getClient().getId() : null);
        dto.setStartDate(contract.getStartDate());
        dto.setEndDate(contract.getEndDate());
        dto.setCostAmount(contract.getCostAmount());
        return dto;
    }
}
