package com.trippaw.route;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "route"
)
@Getter
@Setter
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sequence ASC")
    private List<RoutePlace> places = new ArrayList<>();

    public void addPlace(com.trippaw.place.Place place, long sequence) {
        places.add(new RoutePlace(this, place, sequence));
    }

    public void clearPlaces() {
        places.clear();
    }

}
