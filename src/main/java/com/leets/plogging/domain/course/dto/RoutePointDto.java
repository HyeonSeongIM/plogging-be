package com.leets.plogging.domain.course.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoutePointDto {

    @NotNull
    private Double lat;

    @NotNull
    private Double lng;
}
