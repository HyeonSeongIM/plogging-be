package com.leets.plogging.domain.course.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class MyCourseListResponse {

    private Long userId;
    private List<MyCourseItem> courses;

    @Getter
    @Builder
    public static class MyCourseItem {
        private Long courseId;
        private String title;
        private String areaName;
        private Double distance;
        private Integer estimatedTime;
        private Double rating;
        private String thumbnailUrl;
    }
}
