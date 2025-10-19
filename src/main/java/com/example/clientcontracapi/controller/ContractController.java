package com.example.clientcontracapi.controller;

import com.example.clientcontracapi.dto.ContractDto;
import com.example.clientcontracapi.model.Contract;
import com.example.clientcontracapi.service.ContractService;
import com.example.clientcontracapi.mapper.ContractMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/contracts")
public class ContractController {
    @Autowired
    private ContractService contractService;

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<ContractDto>> getActiveContracts(@PathVariable Long clientId, @RequestParam(required = false) String updateDate) {
        LocalDate now = LocalDate.now();
        List<Contract> contracts;
        if (updateDate != null) {
            contracts = contractService.getActiveContractsForClientByUpdateDate(clientId, now, LocalDate.parse(updateDate));
        } else {
            contracts = contractService.getActiveContractsForClient(clientId, now);
        }
        return ResponseEntity.ok(contracts.stream().map(ContractMapper::toDto).collect(Collectors.toList()));
    }

    @PostMapping
    public ResponseEntity<?> createContract(@RequestBody @Valid ContractDto contractDto) {
        Optional<com.example.clientcontracapi.model.Client> clientOpt = contractService.getClientById(contractDto.getClientId());
        if (clientOpt.isEmpty()) return ResponseEntity.badRequest().body("Client not found");
        Contract contract = new Contract();
        contract.setClient(clientOpt.get());
        contract.setStartDate(contractDto.getStartDate() != null ? contractDto.getStartDate() : LocalDate.now());
        contract.setEndDate(contractDto.getEndDate());
        contract.setCostAmount(contractDto.getCostAmount());
        Contract saved = contractService.saveContract(contract);
        return ResponseEntity.ok(ContractMapper.toDto(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateContract(@PathVariable Long id, @RequestBody @Valid ContractDto contractDto) {
        try {
            Contract updated = contractService.updateContractCost(id, contractDto.getCostAmount());
            return ResponseEntity.ok(ContractMapper.toDto(updated));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/client/{clientId}/sum")
    public ResponseEntity<?> sumActiveContracts(@PathVariable Long clientId) {
        BigDecimal sum = contractService.sumActiveContractsCost(clientId, LocalDate.now());
        return ResponseEntity.ok(sum);
    }
}
