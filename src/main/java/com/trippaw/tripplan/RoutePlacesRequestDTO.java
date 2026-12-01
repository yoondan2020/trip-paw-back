package com.trippaw.tripplan;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class RoutePlacesRequestDTO {
    private List<Long> placeIds;
}
