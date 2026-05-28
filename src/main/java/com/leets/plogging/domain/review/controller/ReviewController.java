package com.leets.plogging.domain.review.controller;

import com.leets.plogging.domain.review.dto.request.CreateReviewRequest;
import com.leets.plogging.domain.review.dto.request.UpdateReviewRequest;
import com.leets.plogging.domain.review.dto.response.ReviewFormResponse;
import com.leets.plogging.domain.review.dto.response.ReviewListResponse;
import com.leets.plogging.domain.review.dto.response.ReviewResponse;
import com.leets.plogging.domain.review.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/list/review/{courseId}")
    public ResponseEntity<ReviewListResponse> getReviews(@PathVariable Long courseId) {
        return ResponseEntity.ok(reviewService.getReviews(courseId));
    }

    @GetMapping("/review/{courseId}")
    public ResponseEntity<ReviewFormResponse> getReviewForm(@PathVariable Long courseId) {
        return ResponseEntity.ok(reviewService.getReviewForm(courseId));
    }

    @PostMapping("/review/{courseId}")
    public ResponseEntity<ReviewResponse> createReview(@PathVariable Long courseId,
                                                        @Valid @RequestBody CreateReviewRequest request) {
        return ResponseEntity.ok(reviewService.createReview(courseId, request));
    }

    @PutMapping("/review/{reviewId}")
    public ResponseEntity<ReviewResponse> updateReview(@PathVariable Long reviewId,
                                                        @Valid @RequestBody UpdateReviewRequest request) {
        return ResponseEntity.ok(reviewService.updateReview(reviewId, request));
    }

    @DeleteMapping("/review/{reviewId}")
    public ResponseEntity<ReviewResponse> deleteReview(@PathVariable Long reviewId) {
        return ResponseEntity.ok(reviewService.deleteReview(reviewId));
    }
}
