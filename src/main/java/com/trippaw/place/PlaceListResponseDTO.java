package com.trippaw.place;

import org.springframework.data.domain.Page;

import java.util.List;

public record PlaceListResponseDTO(
        List<Item> items,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
    public static PlaceListResponseDTO from(Page<Place> result) {
        return new PlaceListResponseDTO(
                result.getContent().stream().map(Item::from).toList(),
                result.getNumber(), result.getSize(), result.getTotalElements(), result.getTotalPages()
        );
    }

    public record Item(
            Long id,
            String contentId,
            int contentTypeId,
            String name,
            String address,
            String thumbnailUrl,
            double mapx,
            double mapy
    ) {
        private static Item from(Place place) {
            return new Item(place.getId(), place.getContentId(), place.getContentTypeId(), place.getName(),
                    place.getAddress(), place.getThumbnailUrl(), place.getMapx(), place.getMapy());
        }
    }
}
