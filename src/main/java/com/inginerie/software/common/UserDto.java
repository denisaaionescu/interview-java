package com.inginerie.software.common;

public class UserDto {
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    private String roleName;
    private Status status;
    private CompanyProfileDto companyProfile;

    public UserDto(Long id, String firstname, String lastname, String email, String roleName, Status status, CompanyProfileDto companyProfile) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.roleName = roleName;
        this.status = status;
        this.companyProfile = companyProfile;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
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
