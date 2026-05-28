package com.leets.plogging.domain.review.service;

import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.course.repository.CourseRepository;
import com.leets.plogging.domain.review.dto.request.CreateReviewRequest;
import com.leets.plogging.domain.review.dto.request.UpdateReviewRequest;
import com.leets.plogging.domain.review.dto.response.ReviewFormResponse;
import com.leets.plogging.domain.review.dto.response.ReviewListResponse;
import com.leets.plogging.domain.review.dto.response.ReviewResponse;
import com.leets.plogging.domain.review.entity.Review;
import com.leets.plogging.domain.review.mapper.ReviewMapper;
import com.leets.plogging.domain.user.entity.User;
import com.leets.plogging.domain.user.service.UserQueryService;
import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewService {

    private final ReviewQueryService reviewQueryService;
    private final ReviewCommandService reviewCommandService;
    private final ReviewMapper reviewMapper;
    private final UserQueryService userQueryService;
    private final CourseRepository courseRepository;

    @Transactional(readOnly = true)
    public ReviewListResponse getReviews(Long courseId) {
        Course course = findCourse(courseId);
        return reviewQueryService.getReviews(course);
    }

    @Transactional(readOnly = true)
    public ReviewFormResponse getReviewForm(Long courseId) {
        Course course = findCourse(courseId);
        return reviewQueryService.getReviewForm(course);
    }

    public ReviewResponse createReview(Long courseId, CreateReviewRequest request) {
        User user = userQueryService.findById(request.getUserId());
        Course course = findCourse(courseId);
        Review review = reviewCommandService.createReview(user, course, request);
        return reviewMapper.toReviewResponse(review, "후기가 저장되었습니다.");
    }

    public ReviewResponse updateReview(Long reviewId, UpdateReviewRequest request) {
        Review review = reviewQueryService.findById(reviewId);
        reviewCommandService.updateReview(review, request);
        return ReviewResponse.builder()
                .reviewId(review.getId())
                .courseId(review.getCourse().getId())
                .message("후기가 수정되었습니다.")
                .build();
    }

    public ReviewResponse deleteReview(Long reviewId) {
        Review review = reviewQueryService.findById(reviewId);
        Long courseId = review.getCourse().getId();
        reviewCommandService.deleteReview(review);
        return ReviewResponse.builder()
                .reviewId(reviewId)
                .courseId(courseId)
                .message("후기가 삭제되었습니다.")
                .build();
    }

    private Course findCourse(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new PloggingException(ErrorCode.COURSE_NOT_FOUND));
    }
}
