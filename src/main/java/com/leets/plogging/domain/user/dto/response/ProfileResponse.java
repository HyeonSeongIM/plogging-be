package com.leets.plogging.domain.user.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ProfileResponse {

    private Long userId;
    private String nickname;
    private String profileImageUrl;
    private TotalSummary totalSummary;
    private List<MyCourseItem> myCourses;
    private List<ActivityRecord> activityRecords;

    @Getter
    @Builder
    public static class TotalSummary {
        private Double totalDistance;
        private Integer totalPloggingCount;
        private String totalTrashAmount;
    }

    @Getter
    @Builder
    public static class MyCourseItem {
        private Long courseId;
        private String title;
        private Double distance;
        private Double rating;
    }

    @Getter
    @Builder
    public static class ActivityRecord {
        private Long ploggingId;
        private String date;
        private String courseName;
        private Double distance;
        private String duration;
        private String trashAmount;
    }
}
