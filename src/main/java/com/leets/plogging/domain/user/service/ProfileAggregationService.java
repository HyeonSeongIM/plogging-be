package com.leets.plogging.domain.user.service;

import com.leets.plogging.domain.course.service.CourseQueryService;
import com.leets.plogging.domain.plogging.service.PloggingQueryService;
import com.leets.plogging.domain.user.dto.response.ProfileResponse;
import com.leets.plogging.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProfileAggregationService {

    private final PloggingQueryService ploggingQueryService;
    private final CourseQueryService courseQueryService;

    public ProfileResponse buildProfileResponse(User user) {
        PloggingQueryService.ProfileSummary summary = ploggingQueryService.getProfileSummary(user.getId());

        ProfileResponse.TotalSummary totalSummary = ProfileResponse.TotalSummary.builder()
                .totalDistance(Math.round(summary.totalDistance() * 10.0) / 10.0)
                .totalPloggingCount(summary.totalCount())
                .totalTrashAmount(summary.totalTrashAmount())
                .build();

        List<ProfileResponse.MyCourseItem> myCourses = courseQueryService.getMyCourseItems(user.getId())
                .stream()
                .limit(5)
                .map(c -> ProfileResponse.MyCourseItem.builder()
                        .courseId(c.getCourseId())
                        .title(c.getTitle())
                        .distance(c.getDistance())
                        .rating(c.getRating())
                        .build())
                .toList();

        List<ProfileResponse.ActivityRecord> activityRecords = ploggingQueryService.getActivityRecords(user.getId())
                .stream()
                .map(r -> ProfileResponse.ActivityRecord.builder()
                        .ploggingId(r.getPloggingId())
                        .date(r.getDate())
                        .courseName(r.getCourseName())
                        .distance(r.getDistance())
                        .duration(r.getDuration())
                        .trashAmount(r.getTrashAmount())
                        .build())
                .toList();

        return ProfileResponse.builder()
                .userId(user.getId())
                .nickname(user.getNickname())
                .profileImageUrl(user.getProfileImageUrl())
                .totalSummary(totalSummary)
                .myCourses(myCourses)
                .activityRecords(activityRecords)
                .build();
    }
}
