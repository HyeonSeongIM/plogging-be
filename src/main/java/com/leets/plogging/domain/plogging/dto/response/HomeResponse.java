package com.leets.plogging.domain.plogging.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class HomeResponse {

    private String nickname;
    private String profileImageUrl;
    private WeeklySummary weeklySummary;
    private List<RecommendedCourseItem> recommendedCourses;
    private List<RecentActivity> recentActivities;

    @Getter
    @Builder
    public static class WeeklySummary {
        private Double distance;
        private Integer ploggingCount;
        private String trashAmount;
    }

    @Getter
    @Builder
    public static class RecommendedCourseItem {
        private Long courseId;
        private String title;
        private String areaName;
        private Double distance;
        private Double rating;
        private Integer reviewCount;
        private String thumbnailUrl;
        private Boolean isFavorite;
    }

    @Getter
    @Builder
    public static class RecentActivity {
        private Long ploggingId;
        private String courseName;
        private String date;
        private Double distance;
        private String duration;
        private String trashAmount;
    }
}
