package com.leets.plogging.domain.course.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CourseListResponse {

    private String category;
    private List<CourseItem> courses;

    @Getter
    @Builder
    public static class CourseItem {
        private Long courseId;
        private String title;
        private String areaName;
        private Double distance;
        private Integer estimatedTime;
        private Double rating;
        private Integer reviewCount;
        private String thumbnailUrl;
        private Boolean isFavorite;
    }
}
