package com.inginerie.software.common.company;

import java.util.List;

public class CompanyListViewDto {
    private final List<CompanyTableDto> compaies;
    private final int currentPage;
    private final int totalPages;
    private final int companyProfileCount;

    public CompanyListViewDto(List<CompanyTableDto> compaies, int currentPage, int totalPages, int companyProfileCount) {
        this.compaies = compaies;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
        this.companyProfileCount = companyProfileCount;
    }

    public List<CompanyTableDto> getCompanies() {
        return compaies;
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
