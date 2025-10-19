package com.example.clientcontracapi.mapper;

import com.example.clientcontracapi.dto.PersonDto;
import com.example.clientcontracapi.dto.CompanyDto;
import com.example.clientcontracapi.model.Person;
import com.example.clientcontracapi.model.Company;

public class ClientMapper {
    public static PersonDto toPersonDto(Person person) {
        if (person == null) return null;
        PersonDto dto = new PersonDto();
        dto.setId(person.getId());
        dto.setName(person.getName());
        dto.setPhone(person.getPhone());
        dto.setEmail(person.getEmail());
        dto.setBirthdate(person.getBirthdate());
        return dto;
    }
    public static CompanyDto toCompanyDto(Company company) {
        if (company == null) return null;
        CompanyDto dto = new CompanyDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setPhone(company.getPhone());
        dto.setEmail(company.getEmail());
        dto.setCompanyIdentifier(company.getCompanyIdentifier());
        return dto;
    }
}

