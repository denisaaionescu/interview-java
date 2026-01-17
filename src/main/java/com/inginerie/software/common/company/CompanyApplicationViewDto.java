package com.inginerie.software.common.company;

public class CompanyApplicationViewDto {
    private final Long id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String companyName;

    public CompanyApplicationViewDto(Long id, String firstName, String lastName, String email, String companyName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.companyName = companyName;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getCompanyName() {
        return companyName;
    }
}
