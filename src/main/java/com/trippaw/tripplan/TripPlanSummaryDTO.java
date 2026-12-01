package com.trippaw.tripplan;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record TripPlanSummaryDTO(
        Long id,
        String name,
        LocalDate startDate,
        int nights,
        Integer areaCode,
        Integer sigunguCode,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static TripPlanSummaryDTO from(TripPlan plan) {
        return new TripPlanSummaryDTO(
                plan.getId(), plan.getName(), plan.getStartDate(), plan.getNights(),
                plan.getAreaCode(), plan.getSigunguCode(), plan.getCreatedAt(), plan.getUpdatedAt()
        );
    }
}
