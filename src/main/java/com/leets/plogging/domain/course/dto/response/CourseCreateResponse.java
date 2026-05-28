package com.leets.plogging.domain.course.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CourseCreateResponse {
    private Long courseId;
    private String message;
}
