package com.trippaw.place;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/places")
public class PlaceController {

    private final PlaceService placeService;

    @GetMapping
    public PlaceListResponseDTO search(
            @RequestParam Integer areaCode,
            @RequestParam(required = false) Integer sigunguCode,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer contentTypeId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        if (areaCode <= 0 || page < 0 || size < 1 || size > 100
                || (sigunguCode != null && sigunguCode <= 0)
                || (contentTypeId != null && contentTypeId <= 0)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "검색 조건을 확인해 주세요.");
        }
        return PlaceListResponseDTO.from(placeService.search(
                areaCode, sigunguCode, keyword, contentTypeId, PageRequest.of(page, size)
        ));
    }

    @GetMapping("/{placeId}")
    public PlaceResponseDTO getPlace(@PathVariable Long placeId) {
        return PlaceResponseDTO.from(placeService.findById(placeId));
    }
}
