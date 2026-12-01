package com.trippaw.tripplan;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class TripPlanRequestDTO {

    private String name;

    private int nights;

    private LocalDate startDate;

    private Integer areaCode;

    private Integer sigunguCode;
}
