package com.trippaw.tripplan;

import com.trippaw.route.Route;
import com.trippaw.user.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tripplan", indexes = {
        @Index(name = "idx_tripplan_creator_updated", columnList = "creator_id,updated_at")
})
@Getter
@Setter
public class TripPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(nullable = false)
    private int nights;

    @Column(name = "area_code")
    private Integer areaCode;

    @Column(name = "sigungu_code")
    private Integer sigunguCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id", nullable = false)
    private User creator;

    @OneToMany(mappedBy = "tripPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sequence ASC")
    private List<TripPlanRoute> dayRoutes = new ArrayList<>();

    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name="updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    public void addDayRoute(Route route, long dayNumber) {
        dayRoutes.add(new TripPlanRoute(this, route, dayNumber));
    }

}
