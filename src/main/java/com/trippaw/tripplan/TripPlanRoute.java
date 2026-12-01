package com.trippaw.tripplan;

import com.trippaw.route.Route;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tripplan_route", uniqueConstraints = {
        @UniqueConstraint(name = "uk_tripplan_route_day", columnNames = {"tripplan_id", "sequence"}),
        @UniqueConstraint(name = "uk_tripplan_route_route", columnNames = "route_id")
})
@Getter
@NoArgsConstructor
public class TripPlanRoute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tripplan_id", nullable = false)
    @JsonIgnore
    private TripPlan tripPlan;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;

    @Column(nullable = false)
    private Long sequence;

    public TripPlanRoute(TripPlan tripPlan, Route route, Long sequence) {
        this.tripPlan = tripPlan;
        this.route = route;
        this.sequence = sequence;
    }

}
