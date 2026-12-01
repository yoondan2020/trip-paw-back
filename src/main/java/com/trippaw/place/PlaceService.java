package com.trippaw.place;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PlaceService {

    private PlaceRepository placeRepository;

    public PlaceService(PlaceRepository placeRepository){
        this.placeRepository = placeRepository;
    }

    public Place findById(Long id) {
        return placeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "장소를 찾을 수 없습니다."));
    }

    public List<Place> findAllByIds(List<Long> ids) {
        return placeRepository.findAllById(ids);
    }

    public Page<Place> search(Integer areaCode, Integer sigunguCode, String keyword,
                              Integer contentTypeId, Pageable pageable) {
        String normalizedKeyword = keyword == null || keyword.isBlank() ? null : keyword.trim();
        return placeRepository.search(areaCode, sigunguCode, normalizedKeyword, contentTypeId, pageable);
    }

    public List<Place> findByAll() {
        return placeRepository.findAll();
    }

    public List<Place> findByKeyword(String keyword){
        return placeRepository.findByname(keyword);
    }

    public List<Place> findByAreacode(Integer areacode){
        return placeRepository.findByAreacode(areacode);
    }

    public List<Place> findByContentTypeId(Integer contentTypeId) {
        return placeRepository.findByContentTypeId(contentTypeId);
    }

    public Place findRandomByContentTypeId(Integer contentTypeId) {
        return placeRepository.findRandomByContentTypeId(contentTypeId);
    }

    public Place findNearPlaceByContentTypeId(double mapx, double mapy, Integer contentTypeId, List<Long> visitedPlaceIds) {
        return placeRepository.findNearPlaceByContentTypeId(mapx, mapy, contentTypeId, visitedPlaceIds);
    }

    public List<Place> findByNearPlace(String mapx, String mapy) {
        return null;
    }

    public void save(Place place){
        placeRepository.save(place);
    }
}
