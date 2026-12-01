package com.trippaw.tripplan;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripPlanRepository extends JpaRepository<TripPlan, Long> {

    List<TripPlan> findByCreatorId(Long creatorId);

    java.util.Optional<TripPlan> findByIdAndCreatorId(Long id, Long creatorId);
}
