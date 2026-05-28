package com.leets.plogging.domain.plogging.service;

import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.course.repository.CourseRepository;
import com.leets.plogging.domain.course.repository.RoutePointRepository;
import com.leets.plogging.domain.favorite.service.FavoriteQueryService;
import com.leets.plogging.domain.plogging.dto.request.EndPloggingRequest;
import com.leets.plogging.domain.plogging.dto.request.StartCoursePloggingRequest;
import com.leets.plogging.domain.plogging.dto.request.StartFreePloggingRequest;
import com.leets.plogging.domain.plogging.dto.response.*;
import com.leets.plogging.domain.plogging.entity.Plogging;
import com.leets.plogging.domain.plogging.mapper.PloggingMapper;
import com.leets.plogging.domain.review.service.ReviewQueryService;
import com.leets.plogging.domain.user.entity.User;
import com.leets.plogging.domain.user.service.UserQueryService;
import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PloggingService {

    private final PloggingQueryService ploggingQueryService;
    private final PloggingCommandService ploggingCommandService;
    private final PloggingMapper ploggingMapper;
    private final UserQueryService userQueryService;
    private final CourseRepository courseRepository;
    private final RoutePointRepository routePointRepository;
    private final FavoriteQueryService favoriteQueryService;
    private final ReviewQueryService reviewQueryService;

    @Transactional(readOnly = true)
    public HomeResponse getHome(Long userId) {
        User user = userQueryService.findById(userId);
        HomeResponse.WeeklySummary weeklySummary = ploggingQueryService.getWeeklySummary(userId);
        List<HomeResponse.RecentActivity> recentActivities = ploggingQueryService.getRecentActivities(userId);

        List<Course> recommendedCourses = courseRepository.findByIsRecommendedTrueAndIsPublicTrueOrderByCreatedAtDesc();
        List<HomeResponse.RecommendedCourseItem> courseItems = recommendedCourses.stream()
                .limit(5)
                .map(c -> HomeResponse.RecommendedCourseItem.builder()
                        .courseId(c.getId())
                        .title(c.getTitle())
                        .areaName(c.getAreaName())
                        .distance(c.getDistance())
                        .rating(reviewQueryService.getAverageRating(c.getId()))
                        .reviewCount(reviewQueryService.getReviewCount(c.getId()))
                        .thumbnailUrl(c.getThumbnailUrl())
                        .isFavorite(favoriteQueryService.isFavorite(userId, c.getId()))
                        .build())
                .toList();

        return HomeResponse.builder()
                .nickname(user.getNickname())
                .profileImageUrl(user.getProfileImageUrl())
                .weeklySummary(weeklySummary)
                .recommendedCourses(courseItems)
                .recentActivities(recentActivities)
                .build();
    }

    public StartFreePloggingResponse startFree(StartFreePloggingRequest request) {
        User user = userQueryService.findById(request.getUserId());
        Plogging plogging = ploggingCommandService.startFree(user);
        return ploggingMapper.toStartFreePloggingResponse(plogging);
    }

    public StartCoursePloggingResponse startCourse(Long courseId, StartCoursePloggingRequest request) {
        User user = userQueryService.findById(request.getUserId());
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new PloggingException(ErrorCode.COURSE_NOT_FOUND));
        Plogging plogging = ploggingCommandService.startCourse(user, course);

        var routePoints = routePointRepository.findByCourseIdOrderByOrderIndexAsc(courseId);
        List<com.leets.plogging.domain.course.dto.RoutePointDto> routePointDtos = routePoints.stream()
                .map(rp -> com.leets.plogging.domain.course.dto.RoutePointDto.builder()
                        .lat(rp.getLat()).lng(rp.getLng()).build())
                .toList();

        return StartCoursePloggingResponse.builder()
                .ploggingId(plogging.getId())
                .courseId(course.getId())
                .courseName(course.getTitle())
                .status(plogging.getStatus().name())
                .startedAt(plogging.getStartedAt().toString())
                .routePoints(routePointDtos)
                .build();
    }

    public EndPloggingResponse endPlogging(Long ploggingId, EndPloggingRequest request) {
        Plogging plogging = ploggingQueryService.findById(ploggingId);
        ploggingCommandService.endPlogging(plogging, request);
        return ploggingMapper.toEndPloggingResponse(plogging);
    }

    @Transactional(readOnly = true)
    public PloggingHistoryResponse getHistory(Long userId) {
        return ploggingQueryService.getHistory(userId);
    }
}
