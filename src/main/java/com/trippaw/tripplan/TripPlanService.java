package com.trippaw.tripplan;

import com.trippaw.place.Place;
import com.trippaw.place.PlaceService;
import com.trippaw.route.Route;
import com.trippaw.user.User;
import com.trippaw.user.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TripPlanService {

    private final TripPlanRepository tripPlanRepository;
    private final UserService userService;
    private final PlaceService placeService;

    @Transactional
    public TripPlanResponseDTO createPlan(TripPlanRequestDTO dto, Principal principal) {
        validateCreateRequest(dto);
        User creator = userService.findByPrincipal(principal);

        TripPlan plan = new TripPlan();
        plan.setName(dto.getName().trim());
        plan.setStartDate(dto.getStartDate());
        plan.setNights(dto.getNights());
        plan.setAreaCode(dto.getAreaCode());
        plan.setSigunguCode(dto.getSigunguCode());
        plan.setCreator(creator);

        for (int day = 1; day <= dto.getNights() + 1; day++) {
            plan.addDayRoute(new Route(), day);
        }

        return TripPlanResponseDTO.from(tripPlanRepository.save(plan));
    }

    @Transactional
    public TripPlanResponseDTO getPlan(Long planId, Principal principal) {
        return TripPlanResponseDTO.from(findOwnedPlan(planId, principal));
    }

    @Transactional
    public List<TripPlanSummaryDTO> getPlans(Principal principal) {
        User creator = userService.findByPrincipal(principal);
        return tripPlanRepository.findByCreatorId(creator.getId()).stream()
                .map(TripPlanSummaryDTO::from)
                .toList();
    }

    @Transactional
    public TripPlanResponseDTO patchPlan(Long planId, TripPlanPatchRequestDTO dto, Principal principal) {
        if (dto == null || dto.getName() == null || dto.getName().isBlank() || dto.getName().trim().length() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "계획 이름은 1~100자로 입력해 주세요.");
        }

        TripPlan plan = findOwnedPlan(planId, principal);
        plan.setName(dto.getName().trim());
        return TripPlanResponseDTO.from(tripPlanRepository.save(plan));
    }

    @Transactional
    public TripPlanResponseDTO replaceDayPlaces(
            Long planId, Long dayNumber, RoutePlacesRequestDTO dto, Principal principal
    ) {
        TripPlan plan = findOwnedPlan(planId, principal);
        if (plan.getAreaCode() == null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "지역 정보가 없는 기존 계획에는 장소를 추가할 수 없습니다.");
        }
        if (dayNumber == null || dayNumber < 1 || dayNumber > plan.getNights() + 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "유효하지 않은 여행 일차입니다.");
        }
        if (dto == null || dto.getPlaceIds() == null || dto.getPlaceIds().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "장소를 한 개 이상 선택해 주세요.");
        }
        if (new HashSet<>(dto.getPlaceIds()).size() != dto.getPlaceIds().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "같은 장소를 중복해서 추가할 수 없습니다.");
        }

        List<Place> places = placeService.findAllByIds(dto.getPlaceIds());
        if (places.size() != dto.getPlaceIds().size()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "장소를 찾을 수 없습니다.");
        }
        places.sort((left, right) -> Integer.compare(
                dto.getPlaceIds().indexOf(left.getId()), dto.getPlaceIds().indexOf(right.getId())
        ));
        if (places.stream().anyMatch(place ->
                !plan.getAreaCode().equals(place.getAreacode())
                        || (plan.getSigunguCode() != null && !plan.getSigunguCode().equals(place.getSigungucode())))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "여행 지역에 포함된 장소만 선택할 수 있습니다.");
        }

        TripPlanRoute dayRoute = plan.getDayRoutes().stream()
                .filter(route -> route.getSequence().equals(dayNumber))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "여행 일정을 찾을 수 없습니다."));
        dayRoute.getRoute().clearPlaces();
        tripPlanRepository.flush();
        for (int index = 0; index < places.size(); index++) {
            dayRoute.getRoute().addPlace(places.get(index), index + 1L);
        }

        return TripPlanResponseDTO.from(tripPlanRepository.save(plan));
    }

    @Transactional
    public void deletePlan(Long planId, Principal principal) {
        tripPlanRepository.delete(findOwnedPlan(planId, principal));
    }

    private TripPlan findOwnedPlan(Long planId, Principal principal) {
        User creator = userService.findByPrincipal(principal);
        return tripPlanRepository.findByIdAndCreatorId(planId, creator.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "여행 계획을 찾을 수 없습니다."));
    }

    private void validateCreateRequest(TripPlanRequestDTO dto) {
        if (dto == null || dto.getName() == null || dto.getName().isBlank() || dto.getName().trim().length() > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "계획 이름은 1~100자로 입력해 주세요.");
        }
        if (dto.getStartDate() == null || dto.getStartDate().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "오늘 이후의 시작일을 입력해 주세요.");
        }
        if (dto.getNights() < 0 || dto.getNights() > 30) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "숙박 일수는 0~30 사이여야 합니다.");
        }
        if (dto.getAreaCode() == null || dto.getAreaCode() <= 0
                || (dto.getSigunguCode() != null && dto.getSigunguCode() <= 0)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "유효한 지역 코드를 입력해 주세요.");
        }
    }
}
