package com.trippaw.place;

public record PlaceResponseDTO(
        Long id,
        String contentId,
        int contentTypeId,
        String name,
        String address,
        String detailAddress,
        String tel,
        String homepage,
        String thumbnailUrl,
        String overview,
        double mapx,
        double mapy
) {
    public static PlaceResponseDTO from(Place place) {
        return new PlaceResponseDTO(
                place.getId(), place.getContentId(), place.getContentTypeId(), place.getName(),
                place.getAddress(), place.getDetailAddress(), place.getTel(), place.getHomepage(),
                place.getThumbnailUrl(), place.getOverview(), place.getMapx(), place.getMapy()
        );
    }
}
