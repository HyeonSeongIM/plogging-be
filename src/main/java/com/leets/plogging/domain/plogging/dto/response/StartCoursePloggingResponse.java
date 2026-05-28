package com.leets.plogging.domain.plogging.dto.response;

import com.leets.plogging.domain.course.dto.RoutePointDto;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class StartCoursePloggingResponse {
    private Long ploggingId;
    private Long courseId;
    private String courseName;
    private String status;
    private String startedAt;
    private List<RoutePointDto> routePoints;
}
