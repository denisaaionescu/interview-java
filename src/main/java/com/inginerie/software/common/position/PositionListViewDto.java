package com.inginerie.software.common.position;

import com.inginerie.software.common.position.PositionTableDto;

import java.util.List;

public class PositionListViewDto {
    private final List<PositionTableDto> positions;
    private final int currentPage;
    private final int totalPages;
    private final int positionsCount;

    public PositionListViewDto(List<PositionTableDto> positions, int currentPage, int totalPages, int positionsCount) {
        this.positions = positions;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
        this.positionsCount = positionsCount;
    }

    public List<PositionTableDto> getPositions() {
        return positions;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public int getPositionsCount() {
        return positionsCount;
    }
}
