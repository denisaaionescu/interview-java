package com.inginerie.software.common.student;

import com.inginerie.software.common.ItemsPerPage;
import com.inginerie.software.common.Pagination;
import com.inginerie.software.common.position.PositionTableDto;

import java.util.List;

public class StudentListViewDto {
    private final List<StudentTableDto> students;
    private Pagination pagination;

    public StudentListViewDto(List<StudentTableDto> students, Pagination pagination) {
        this.students = students;
        this.pagination = pagination;
    }

    public List<StudentTableDto> getStudents() {
        return students;
    }

    public void setPagination(Pagination pagination) {
        this.pagination = pagination;
    }

    public Pagination getPagination() {
        return pagination;
    }
}
