package com.leets.plogging.domain.course.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class SearchCourseResponse {

    private List<SearchCourseItem> courses;

    @Getter
    @Builder
    public static class SearchCourseItem {
        private Long courseId;
        private String title;
        private String areaName;
        private Double distance;
        private Double rating;
        private Integer reviewCount;
        private String thumbnailUrl;
    }
}
