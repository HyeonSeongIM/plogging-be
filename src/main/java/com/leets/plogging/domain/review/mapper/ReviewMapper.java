package com.leets.plogging.domain.review.mapper;

import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.review.dto.response.ReviewFormResponse;
import com.leets.plogging.domain.review.dto.response.ReviewListResponse;
import com.leets.plogging.domain.review.dto.response.ReviewResponse;
import com.leets.plogging.domain.review.entity.Review;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class ReviewMapper {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public ReviewListResponse.ReviewItem toReviewItem(Review review) {
        return ReviewListResponse.ReviewItem.builder()
                .reviewId(review.getId())
                .userId(review.getUser().getId())
                .nickname(review.getUser().getNickname())
                .rating(review.getRating())
                .content(review.getContent())
                .createdAt(review.getCreatedAt() != null ? review.getCreatedAt().format(DATE_FORMATTER) : null)
                .build();
    }

    public ReviewListResponse toReviewListResponse(Course course, Double averageRating,
                                                    Integer reviewCount, List<Review> reviews) {
        return ReviewListResponse.builder()
                .courseId(course.getId())
                .courseName(course.getTitle())
                .averageRating(averageRating != null ? Math.round(averageRating * 10.0) / 10.0 : 0.0)
                .reviewCount(reviewCount)
                .reviews(reviews.stream().map(this::toReviewItem).toList())
                .build();
    }

    public ReviewFormResponse toReviewFormResponse(Course course) {
        return ReviewFormResponse.builder()
                .courseId(course.getId())
                .courseName(course.getTitle())
                .thumbnailUrl(course.getThumbnailUrl())
                .build();
    }

    public ReviewResponse toReviewResponse(Review review, String message) {
        return ReviewResponse.builder()
                .reviewId(review.getId())
                .courseId(review.getCourse().getId())
                .message(message)
                .build();
    }
}
