package com.inginerie.software.common.student;

import com.inginerie.software.common.position.PositionTableDto;

import java.util.List;

public class StudentListViewDto {
    private final List<StudentTableDto> students;
    private final int currentPage;
    private final int totalPages;
    private final int studentsCount;

    public StudentListViewDto(List<StudentTableDto> students, int currentPage, int totalPages, int studentsCount) {
        this.students = students;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
        this.studentsCount = studentsCount;
    }

    public List<StudentTableDto> getStudents() {
        return students;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public int getStudentsCount() {
        return studentsCount;
    }
}
