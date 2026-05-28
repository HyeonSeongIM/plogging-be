package com.leets.plogging.domain.course.dto.response;

import com.leets.plogging.domain.course.dto.RoutePointDto;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class MyCourseDetailResponse {

    private Long courseId;
    private Long userId;
    private String title;
    private String areaName;
    private Double distance;
    private Integer estimatedTime;
    private String description;
    private List<RoutePointDto> routePoints;
    private Boolean isOwner;
    private Boolean canEdit;
}
