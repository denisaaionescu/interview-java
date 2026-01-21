package com.inginerie.software.common.company;

import java.util.List;

public class CompanyListViewDto {
    private final List<CompanyTableDto> companies;
    private final int currentPage;
    private final int totalPages;
    private final int companyProfileCount;

    public CompanyListViewDto(List<CompanyTableDto> companies, int currentPage, int totalPages, int companyProfileCount) {
        this.companies = companies;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
        this.companyProfileCount = companyProfileCount;
    }

    public List<CompanyTableDto> getCompanies() {
        return companies;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public int getCompanyProfileCount() {
        return companyProfileCount;
    }
}
