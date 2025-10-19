package com.example.clientcontracapi.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Company extends Client {
    @NotBlank
    @Pattern(regexp = "^[a-zA-Z0-9-]+$", message = "Invalid company identifier")
    private String companyIdentifier;

    public String getCompanyIdentifier() { return companyIdentifier; }
    public void setCompanyIdentifier(String companyIdentifier) { this.companyIdentifier = companyIdentifier; }
}
