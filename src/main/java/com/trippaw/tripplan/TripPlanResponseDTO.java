package com.trippaw.tripplan;

import com.trippaw.route.RoutePlace;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record TripPlanResponseDTO(
        Long id,
        String name,
        LocalDate startDate,
        int nights,
        Integer areaCode,
        Integer sigunguCode,
        List<Day> days,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static TripPlanResponseDTO from(TripPlan plan) {
        List<Day> days = plan.getDayRoutes().stream()
                .map(dayRoute -> new Day(
                        dayRoute.getSequence(),
                        plan.getStartDate() == null ? null : plan.getStartDate().plusDays(dayRoute.getSequence() - 1),
                        dayRoute.getRoute().getPlaces().stream()
                                .map(routePlace -> PlaceItem.from(routePlace.getPlace(), routePlace.getSequence()))
                                .toList()
                ))
                .toList();

        return new TripPlanResponseDTO(
                plan.getId(), plan.getName(), plan.getStartDate(), plan.getNights(),
                plan.getAreaCode(), plan.getSigunguCode(), days, plan.getCreatedAt(), plan.getUpdatedAt()
        );
    }

    public record Day(Long dayNumber, LocalDate date, List<PlaceItem> places) { }

    public record PlaceItem(
            Long id,
            String name,
            String address,
            String thumbnailUrl,
            double mapx,
            double mapy,
            Long sequence
    ) {
        private static PlaceItem from(com.trippaw.place.Place place, Long sequence) {
            return new PlaceItem(
                    place.getId(), place.getName(), place.getAddress(), place.getThumbnailUrl(),
                    place.getMapx(), place.getMapy(), sequence
            );
        }
    }
}
