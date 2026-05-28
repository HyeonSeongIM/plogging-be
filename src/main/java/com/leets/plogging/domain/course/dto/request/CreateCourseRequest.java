package com.leets.plogging.domain.course.dto.request;

import com.leets.plogging.domain.course.dto.RoutePointDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class CreateCourseRequest {

    @NotNull
    private Long userId;

    @NotBlank
    private String title;

    private String description;

    private String areaName;

    private Double distance;

    private Integer estimatedTime;

    @Valid
    private List<RoutePointDto> routePoints;

    private Boolean isPublic = true;
}
