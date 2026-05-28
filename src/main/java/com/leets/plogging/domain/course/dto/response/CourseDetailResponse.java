package com.leets.plogging.domain.course.dto.response;

import com.leets.plogging.domain.course.dto.RoutePointDto;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class CourseDetailResponse {

    private Long courseId;
    private String title;
    private String areaName;
    private Double distance;
    private Integer estimatedTime;
    private String description;
    private Double rating;
    private Integer reviewCount;
    private List<RoutePointDto> routePoints;
    private Boolean isFavorite;
    private List<PreviewReview> previewReviews;

    @Getter
    @Builder
    public static class PreviewReview {
        private Long reviewId;
        private String nickname;
        private Integer rating;
        private String content;
    }
}
