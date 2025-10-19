package com.example.clientcontracapi.controller;

import com.example.clientcontracapi.dto.PersonDto;
import com.example.clientcontracapi.dto.CompanyDto;
import com.example.clientcontracapi.model.Person;
import com.example.clientcontracapi.model.Company;
import com.example.clientcontracapi.model.Client;
import com.example.clientcontracapi.service.ClientService;
import com.example.clientcontracapi.mapper.ClientMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.Optional;

@RestController
@RequestMapping("/clients")
public class ClientController {
    @Autowired
    private ClientService clientService;

    @PostMapping("/person")
    public ResponseEntity<?> createPerson(@RequestBody @Valid PersonDto personDto) {
        Person person = new Person();
        person.setName(personDto.getName());
        person.setPhone(personDto.getPhone());
        person.setEmail(personDto.getEmail());
        person.setBirthdate(personDto.getBirthdate());
        Person saved = clientService.savePerson(person);
        return ResponseEntity.ok(ClientMapper.toPersonDto(saved));
    }
    @PostMapping("/company")
    public ResponseEntity<?> createCompany(@RequestBody @Valid CompanyDto companyDto) {
        Company company = new Company();
        company.setName(companyDto.getName());
        company.setPhone(companyDto.getPhone());
        company.setEmail(companyDto.getEmail());
        company.setCompanyIdentifier(companyDto.getCompanyIdentifier());
        Company saved = clientService.saveCompany(company);
        return ResponseEntity.ok(ClientMapper.toCompanyDto(saved));
    }
    @PutMapping("/person/{id}")
    public ResponseEntity<?> updatePerson(@PathVariable Long id, @RequestBody @Valid PersonDto personDto) {
        Optional<Client> clientOpt = clientService.getClient(id);
        if (clientOpt.isEmpty() || !(clientOpt.get() instanceof Person)) return ResponseEntity.notFound().build();
        Person person = (Person) clientOpt.get();
        person.setName(personDto.getName());
        person.setPhone(personDto.getPhone());
        person.setEmail(personDto.getEmail());
        Person saved = clientService.savePerson(person);
        return ResponseEntity.ok(ClientMapper.toPersonDto(saved));
    }
    @PutMapping("/company/{id}")
    public ResponseEntity<?> updateCompany(@PathVariable Long id, @RequestBody @Valid CompanyDto companyDto) {
        Optional<Client> clientOpt = clientService.getClient(id);
        if (clientOpt.isEmpty() || !(clientOpt.get() instanceof Company)) return ResponseEntity.notFound().build();
        Company company = (Company) clientOpt.get();
        company.setName(companyDto.getName());
        company.setPhone(companyDto.getPhone());
        company.setEmail(companyDto.getEmail());
        Company saved = clientService.saveCompany(company);
        return ResponseEntity.ok(ClientMapper.toCompanyDto(saved));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClient(@PathVariable Long id) {
        Optional<Client> clientOpt = clientService.getClient(id);
        if (clientOpt.isEmpty()) return ResponseEntity.notFound().build();
        clientService.endContractsAndDeleteClient(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getClient(@PathVariable Long id) {
        Optional<Client> clientOpt = clientService.getClient(id);
        if (clientOpt.isEmpty()) return ResponseEntity.notFound().build();
        Client client = clientOpt.get();
        if (client instanceof Person) {
            return ResponseEntity.ok(ClientMapper.toPersonDto((Person) client));
        } else if (client instanceof Company) {
            return ResponseEntity.ok(ClientMapper.toCompanyDto((Company) client));
        } else {
            return ResponseEntity.status(500).body("Unknown client type");
        }
    }
}
