package com.inginerie.software.common.position;

import com.inginerie.software.common.pagination.Pagination;
import com.inginerie.software.common.position.PositionTableDto;

import java.util.List;

public class PositionListViewDto {
    private final List<PositionTableDto> positions;
    private Pagination pagination;

    public PositionListViewDto(List<PositionTableDto> positions, Pagination pagination) {
        this.positions = positions;
        this.pagination = pagination;
    }

    public List<PositionTableDto> getPositions() {
        return positions;
    }

    public Pagination getPagination() {
        return pagination;
    }

    public void setPagination(Pagination pagination) {
        this.pagination = pagination;
    }
}
