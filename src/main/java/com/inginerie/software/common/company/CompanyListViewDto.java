package com.inginerie.software.common.company;

import com.inginerie.software.common.pagination.Pagination;

import java.util.List;

public class CompanyListViewDto {
    private final List<CompanyTableDto> companies;
    private Pagination pagination;

    public CompanyListViewDto(List<CompanyTableDto> companies, Pagination pagination) {
        this.companies = companies;
        this.pagination = pagination;
    }

    public List<CompanyTableDto> getCompanies() {
        return companies;
    }

    public void setPagination(Pagination pagination) {
        this.pagination = pagination;
    }

    public Pagination getPagination() {
        return pagination;
    }
}
