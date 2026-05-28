package com.leets.plogging.domain.favorite.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FavoriteListResponse {

    private Long userId;
    private List<FavoriteCourseItem> favorites;

    @Getter
    @Builder
    public static class FavoriteCourseItem {
        private Long courseId;
        private String title;
        private String areaName;
        private Double distance;
        private Double rating;
        private String thumbnailUrl;
    }
}
