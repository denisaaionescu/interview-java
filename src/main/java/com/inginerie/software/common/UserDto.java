package com.inginerie.software.common;

import com.inginerie.software.common.company.CompanyProfileDto;

public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Status status;
    private CompanyProfileDto companyProfile;

    public UserDto(Long id, String firstname, String lastname, String email, Status status, CompanyProfileDto companyProfile) {
        this.id = id;
        this.firstName = firstname;
        this.lastName = lastname;
        this.email = email;
        this.status = status;
        this.companyProfile = companyProfile;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public CompanyProfileDto getCompanyProfile() {
        return companyProfile;
    }

    public void setCompanyProfile(CompanyProfileDto companyProfile) {
        this.companyProfile = companyProfile;
    }
}
