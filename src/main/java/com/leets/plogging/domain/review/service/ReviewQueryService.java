package com.leets.plogging.domain.review.service;

import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.review.dto.response.ReviewFormResponse;
import com.leets.plogging.domain.review.dto.response.ReviewListResponse;
import com.leets.plogging.domain.review.entity.Review;
import com.leets.plogging.domain.review.mapper.ReviewMapper;
import com.leets.plogging.domain.review.repository.ReviewRepository;
import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewQueryService {

    private final ReviewRepository reviewRepository;
    private final ReviewMapper reviewMapper;

    public ReviewListResponse getReviews(Course course) {
        List<Review> reviews = reviewRepository.findByCourseIdOrderByCreatedAtDesc(course.getId());
        Double avgRating = reviewRepository.findAverageRatingByCourseId(course.getId());
        Integer count = reviewRepository.countByCourseId(course.getId());
        return reviewMapper.toReviewListResponse(course, avgRating, count, reviews);
    }

    public ReviewFormResponse getReviewForm(Course course) {
        return reviewMapper.toReviewFormResponse(course);
    }

    public List<ReviewListResponse.ReviewItem> getPreviewReviews(Long courseId) {
        return reviewRepository.findByCourseIdOrderByCreatedAtDesc(courseId, PageRequest.of(0, 3))
                .stream()
                .map(reviewMapper::toReviewItem)
                .toList();
    }

    public Double getAverageRating(Long courseId) {
        Double avg = reviewRepository.findAverageRatingByCourseId(courseId);
        return avg != null ? Math.round(avg * 10.0) / 10.0 : 0.0;
    }

    public Integer getReviewCount(Long courseId) {
        Integer count = reviewRepository.countByCourseId(courseId);
        return count != null ? count : 0;
    }

    public Review findById(Long reviewId) {
        return reviewRepository.findById(reviewId)
                .orElseThrow(() -> new PloggingException(ErrorCode.REVIEW_NOT_FOUND));
    }
}
