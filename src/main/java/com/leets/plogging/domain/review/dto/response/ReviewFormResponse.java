package com.leets.plogging.domain.review.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ReviewFormResponse {
    private Long courseId;
    private String courseName;
    private String thumbnailUrl;
}
