package com.leets.plogging.domain.favorite.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ToggleFavoriteResponse {
    private Long courseId;
    private Boolean isFavorite;
    private String message;
}
