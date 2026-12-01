package com.trippaw.tripplan;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/plans")
public class TripPlanController {

    private final TripPlanService tripPlanService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TripPlanResponseDTO createPlan(@RequestBody TripPlanRequestDTO dto, Principal principal) {
        return tripPlanService.createPlan(dto, principal);
    }

    @GetMapping
    public List<TripPlanSummaryDTO> getPlans(Principal principal) {
        return tripPlanService.getPlans(principal);
    }

    @GetMapping("/{planId}")
    public TripPlanResponseDTO getPlan(@PathVariable Long planId, Principal principal) {
        return tripPlanService.getPlan(planId, principal);
    }

    @PatchMapping("/{planId}")
    public TripPlanResponseDTO patchPlan(
            @PathVariable Long planId,
            @RequestBody TripPlanPatchRequestDTO dto,
            Principal principal
    ) {
        return tripPlanService.patchPlan(planId, dto, principal);
    }

    @PutMapping("/{planId}/days/{dayNumber}/places")
    public TripPlanResponseDTO replaceDayPlaces(
            @PathVariable Long planId,
            @PathVariable Long dayNumber,
            @RequestBody RoutePlacesRequestDTO dto,
            Principal principal
    ) {
        return tripPlanService.replaceDayPlaces(planId, dayNumber, dto, principal);
    }

    @DeleteMapping("/{planId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlan(@PathVariable Long planId, Principal principal) {
        tripPlanService.deletePlan(planId, principal);
    }
}
