package com.example.clientcontracapi.service;

import com.example.clientcontracapi.model.Contract;
import com.example.clientcontracapi.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.Optional;

@Service
public class ContractService {
    @Autowired
    private ContractRepository contractRepository;

    @Autowired
    private com.example.clientcontracapi.repository.ClientRepository clientRepository;

    public Contract saveContract(Contract contract) {
        // Set startDate to now if not provided
        if (contract.getStartDate() == null) {
            contract.setStartDate(LocalDate.now());
        }
        // Always set updateDate to now
        contract.setUpdateDate(LocalDate.now());
        return contractRepository.save(contract);
    }
    public Contract updateContractCost(Long contractId, BigDecimal newCostAmount) {
        Optional<Contract> contractOpt = contractRepository.findById(contractId);
        if (contractOpt.isEmpty()) throw new IllegalArgumentException("Contract not found");
        Contract contract = contractOpt.get();
        contract.setCostAmount(newCostAmount);
        contract.setUpdateDate(LocalDate.now());
        return contractRepository.save(contract);
    }
    public List<Contract> getActiveContractsForClient(Long clientId, LocalDate now) {
        return contractRepository.findByClientIdAndEndDateAfter(clientId, now);
    }
    public List<Contract> getActiveContractsForClientByUpdateDate(Long clientId, LocalDate now, LocalDate updateDate) {
        return contractRepository.findByClientIdAndEndDateAfterAndUpdateDate(clientId, now, updateDate);
    }
    public BigDecimal sumActiveContractsCost(Long clientId, LocalDate now) {
        BigDecimal sum = contractRepository.sumActiveContractsCost(clientId, now);
        return sum != null ? sum : BigDecimal.ZERO;
    }
    public Optional<Contract> getContract(Long id) {
        return contractRepository.findById(id);
    }
    public Optional<com.example.clientcontracapi.model.Client> getClientById(Long id) {
        return clientRepository.findById(id);
    }
}
