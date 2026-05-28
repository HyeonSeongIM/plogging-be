package com.leets.plogging.domain.review.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ReviewListResponse {

    private Long courseId;
    private String courseName;
    private Double averageRating;
    private Integer reviewCount;
    private List<ReviewItem> reviews;

    @Getter
    @Builder
    public static class ReviewItem {
        private Long reviewId;
        private Long userId;
        private String nickname;
        private Integer rating;
        private String content;
        private String createdAt;
    }
}
