package com.leets.plogging.domain.review.service;

import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.review.dto.request.CreateReviewRequest;
import com.leets.plogging.domain.review.dto.request.UpdateReviewRequest;
import com.leets.plogging.domain.review.entity.Review;
import com.leets.plogging.domain.review.repository.ReviewRepository;
import com.leets.plogging.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewCommandService {

    private final ReviewRepository reviewRepository;

    public Review createReview(User user, Course course, CreateReviewRequest request) {
        Review review = Review.builder()
                .user(user)
                .course(course)
                .rating(request.getRating())
                .content(request.getContent())
                .build();
        return reviewRepository.save(review);
    }

    public Review updateReview(Review review, UpdateReviewRequest request) {
        review.update(request.getRating(), request.getContent());
        return review;
    }

    public void deleteReview(Review review) {
        reviewRepository.delete(review);
    }
}
