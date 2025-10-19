package com.example.clientcontracapi.validation;

import com.example.clientcontracapi.dto.ContractDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ContractDatesValidator implements ConstraintValidator<ValidContractDates, ContractDto> {

    @Override
    public void initialize(ValidContractDates constraintAnnotation) {
    }

    @Override
    public boolean isValid(ContractDto contractDto, ConstraintValidatorContext context) {
        if (contractDto == null) {
            return true;
        }

        // If endDate is null, it's valid (contracts can have no end date)
        if (contractDto.getEndDate() == null) {
            return true;
        }

        // If startDate is null, it will be set to current date by the service
        if (contractDto.getStartDate() == null) {
            return true;
        }

        // EndDate must be after or equal to startDate
        return !contractDto.getEndDate().isBefore(contractDto.getStartDate());
    }
}

