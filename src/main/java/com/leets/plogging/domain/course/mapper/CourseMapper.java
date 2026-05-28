package com.leets.plogging.domain.course.mapper;

import com.leets.plogging.domain.course.dto.RoutePointDto;
import com.leets.plogging.domain.course.dto.request.CreateCourseRequest;
import com.leets.plogging.domain.course.dto.response.*;
import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.course.entity.RoutePoint;
import com.leets.plogging.domain.review.dto.response.ReviewListResponse;
import com.leets.plogging.domain.user.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.IntStream;

@Component
public class CourseMapper {

    public Course toEntity(CreateCourseRequest request, User creator) {
        return Course.builder()
                .creator(creator)
                .title(request.getTitle())
                .description(request.getDescription())
                .areaName(request.getAreaName())
                .distance(request.getDistance())
                .estimatedTime(request.getEstimatedTime())
                .isPublic(request.getIsPublic() != null ? request.getIsPublic() : true)
                .build();
    }

    public List<RoutePoint> toRoutePointEntities(Course course, List<RoutePointDto> dtos) {
        return IntStream.range(0, dtos.size())
                .mapToObj(i -> RoutePoint.builder()
                        .course(course)
                        .lat(dtos.get(i).getLat())
                        .lng(dtos.get(i).getLng())
                        .orderIndex(i)
                        .build())
                .toList();
    }

    public List<RoutePointDto> toRoutePointDtos(List<RoutePoint> routePoints) {
        return routePoints.stream()
                .map(rp -> RoutePointDto.builder().lat(rp.getLat()).lng(rp.getLng()).build())
                .toList();
    }

    public CourseListResponse.CourseItem toCourseItem(Course course, Double rating,
                                                       Integer reviewCount, Boolean isFavorite) {
        return CourseListResponse.CourseItem.builder()
                .courseId(course.getId())
                .title(course.getTitle())
                .areaName(course.getAreaName())
                .distance(course.getDistance())
                .estimatedTime(course.getEstimatedTime())
                .rating(rating)
                .reviewCount(reviewCount)
                .thumbnailUrl(course.getThumbnailUrl())
                .isFavorite(isFavorite)
                .build();
    }

    public MyCourseListResponse.MyCourseItem toMyCourseItem(Course course, Double rating) {
        return MyCourseListResponse.MyCourseItem.builder()
                .courseId(course.getId())
                .title(course.getTitle())
                .areaName(course.getAreaName())
                .distance(course.getDistance())
                .estimatedTime(course.getEstimatedTime())
                .rating(rating)
                .thumbnailUrl(course.getThumbnailUrl())
                .build();
    }

    public CourseDetailResponse toCourseDetailResponse(Course course, Double rating, Integer reviewCount,
                                                         Boolean isFavorite, List<RoutePoint> routePoints,
                                                         List<ReviewListResponse.ReviewItem> previewReviews) {
        return CourseDetailResponse.builder()
                .courseId(course.getId())
                .title(course.getTitle())
                .areaName(course.getAreaName())
                .distance(course.getDistance())
                .estimatedTime(course.getEstimatedTime())
                .description(course.getDescription())
                .rating(rating)
                .reviewCount(reviewCount)
                .routePoints(toRoutePointDtos(routePoints))
                .isFavorite(isFavorite)
                .previewReviews(previewReviews.stream()
                        .map(r -> CourseDetailResponse.PreviewReview.builder()
                                .reviewId(r.getReviewId())
                                .nickname(r.getNickname())
                                .rating(r.getRating())
                                .content(r.getContent())
                                .build())
                        .toList())
                .build();
    }

    public MyCourseDetailResponse toMyCourseDetailResponse(Course course, Long requestUserId,
                                                             List<RoutePoint> routePoints) {
        boolean isOwner = course.getCreator() != null
                && course.getCreator().getId().equals(requestUserId);
        return MyCourseDetailResponse.builder()
                .courseId(course.getId())
                .userId(course.getCreator() != null ? course.getCreator().getId() : null)
                .title(course.getTitle())
                .areaName(course.getAreaName())
                .distance(course.getDistance())
                .estimatedTime(course.getEstimatedTime())
                .description(course.getDescription())
                .routePoints(toRoutePointDtos(routePoints))
                .isOwner(isOwner)
                .canEdit(isOwner)
                .build();
    }
}
