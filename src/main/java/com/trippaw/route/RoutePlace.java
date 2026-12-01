package com.trippaw.route;

import com.trippaw.place.Place;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "route_place", uniqueConstraints = {
        @UniqueConstraint(name = "uk_route_place_sequence", columnNames = {"route_id", "sequence"}),
        @UniqueConstraint(name = "uk_route_place_place", columnNames = {"route_id", "place_id"})
})
@Getter
@NoArgsConstructor
public class RoutePlace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_id", nullable = false)
    @JsonIgnore
    private Route route;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_id", nullable = false)
    private Place place;

    @Column(nullable = false)
    private Long sequence;

    public RoutePlace(Route route, Place place, Long sequence) {
        this.route = route;
        this.place = place;
        this.sequence = sequence;
    }

}
