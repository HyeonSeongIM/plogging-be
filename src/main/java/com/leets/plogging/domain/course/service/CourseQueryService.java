package com.leets.plogging.domain.course.service;

import com.leets.plogging.domain.course.dto.response.*;
import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.course.entity.CourseCategory;
import com.leets.plogging.domain.course.entity.RoutePoint;
import com.leets.plogging.domain.course.mapper.CourseMapper;
import com.leets.plogging.domain.course.repository.CourseRepository;
import com.leets.plogging.domain.course.repository.RoutePointRepository;
import com.leets.plogging.domain.favorite.service.FavoriteQueryService;
import com.leets.plogging.domain.review.service.ReviewQueryService;
import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CourseQueryService {

    private final CourseRepository courseRepository;
    private final RoutePointRepository routePointRepository;
    private final FavoriteQueryService favoriteQueryService;
    private final ReviewQueryService reviewQueryService;
    private final CourseMapper courseMapper;

    public CourseListResponse getRecommendedCourses(CourseCategory category, Long userId) {
        List<Course> courses = switch (category) {
            case LIKE -> courseRepository.findRecommendedOrderByRatingDesc();
            case DISTANCE -> courseRepository.findRecommendedOrderByDistanceAsc();
            default -> courseRepository.findByIsRecommendedTrueAndIsPublicTrueOrderByCreatedAtDesc();
        };

        List<CourseListResponse.CourseItem> items = courses.stream()
                .map(c -> courseMapper.toCourseItem(
                        c,
                        reviewQueryService.getAverageRating(c.getId()),
                        reviewQueryService.getReviewCount(c.getId()),
                        favoriteQueryService.isFavorite(userId, c.getId())))
                .toList();

        return CourseListResponse.builder()
                .category(category.name().toLowerCase())
                .courses(items)
                .build();
    }

    public MyCourseListResponse getMyCourses(Long userId) {
        List<Course> courses = courseRepository.findByCreatorIdOrderByCreatedAtDesc(userId);
        List<MyCourseListResponse.MyCourseItem> items = courses.stream()
                .map(c -> courseMapper.toMyCourseItem(c, reviewQueryService.getAverageRating(c.getId())))
                .toList();
        return MyCourseListResponse.builder().userId(userId).courses(items).build();
    }

    public CourseDetailResponse getCourseDetail(Long courseId, Long userId) {
        Course course = findById(courseId);
        List<RoutePoint> routePoints = routePointRepository.findByCourseIdOrderByOrderIndexAsc(courseId);
        Double rating = reviewQueryService.getAverageRating(courseId);
        Integer reviewCount = reviewQueryService.getReviewCount(courseId);
        Boolean isFavorite = favoriteQueryService.isFavorite(userId, courseId);
        var previewReviews = reviewQueryService.getPreviewReviews(courseId);
        return courseMapper.toCourseDetailResponse(course, rating, reviewCount, isFavorite, routePoints, previewReviews);
    }

    public MyCourseDetailResponse getMyCourseDetail(Long courseId, Long requestUserId) {
        Course course = findById(courseId);
        List<RoutePoint> routePoints = routePointRepository.findByCourseIdOrderByOrderIndexAsc(courseId);
        return courseMapper.toMyCourseDetailResponse(course, requestUserId, routePoints);
    }

    public SearchCourseResponse searchCourses(String keyword) {
        List<Course> courses = courseRepository.searchByKeyword(keyword);
        List<SearchCourseResponse.SearchCourseItem> items = courses.stream()
                .map(c -> SearchCourseResponse.SearchCourseItem.builder()
                        .courseId(c.getId())
                        .title(c.getTitle())
                        .areaName(c.getAreaName())
                        .distance(c.getDistance())
                        .rating(reviewQueryService.getAverageRating(c.getId()))
                        .reviewCount(reviewQueryService.getReviewCount(c.getId()))
                        .thumbnailUrl(c.getThumbnailUrl())
                        .build())
                .toList();
        return SearchCourseResponse.builder().courses(items).build();
    }

    public Course findById(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new PloggingException(ErrorCode.COURSE_NOT_FOUND));
    }

    public List<MyCourseListResponse.MyCourseItem> getMyCourseItems(Long userId) {
        return courseRepository.findByCreatorIdOrderByCreatedAtDesc(userId).stream()
                .map(c -> courseMapper.toMyCourseItem(c, reviewQueryService.getAverageRating(c.getId())))
                .toList();
    }
}
