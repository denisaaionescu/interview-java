package com.inginerie.software.common;

public record CompanyDetails(
    Long id,
    String representativeFirstName,
    String representativeLastName,
    String representativeEmail,
    Status companyStatus,
    CompanyProfile companyProfile
) {}