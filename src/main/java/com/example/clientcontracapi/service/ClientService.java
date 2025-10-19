package com.example.clientcontracapi.service;

import com.example.clientcontracapi.model.Client;
import com.example.clientcontracapi.model.Contract;
import com.example.clientcontracapi.model.Person;
import com.example.clientcontracapi.model.Company;
import com.example.clientcontracapi.repository.ClientRepository;
import com.example.clientcontracapi.repository.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private ContractRepository contractRepository;

    public Optional<Client> getClient(Long id) {
        return clientRepository.findById(id);
    }
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }
    @Transactional
    public void endContractsAndDeleteClient(Long clientId) {
        List<Contract> contracts = contractRepository.findByClientId(clientId);
        LocalDate now = LocalDate.now();
        for (Contract contract : contracts) {
            if (contract.getEndDate() == null || contract.getEndDate().isAfter(now)) {
                contract.setEndDate(now);
            }
            // Detach contract from client to avoid FK issues while preserving the contract history
            contract.setClient(null);
            contractRepository.save(contract);
        }
        clientRepository.deleteById(clientId);
    }
    public Person savePerson(Person person) {
        return (Person) clientRepository.save(person);
    }

    public Company saveCompany(Company company) {
        return (Company) clientRepository.save(company);
    }
}
