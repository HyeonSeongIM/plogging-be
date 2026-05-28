package com.leets.plogging.domain.favorite.mapper;

import com.leets.plogging.domain.favorite.dto.response.FavoriteListResponse;
import com.leets.plogging.domain.favorite.entity.Favorite;
import com.leets.plogging.domain.review.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FavoriteMapper {

    private final ReviewRepository reviewRepository;

    public FavoriteListResponse.FavoriteCourseItem toFavoriteCourseItem(Favorite favorite) {
        var course = favorite.getCourse();
        Double avgRating = reviewRepository.findAverageRatingByCourseId(course.getId());
        return FavoriteListResponse.FavoriteCourseItem.builder()
                .courseId(course.getId())
                .title(course.getTitle())
                .areaName(course.getAreaName())
                .distance(course.getDistance())
                .rating(avgRating != null ? Math.round(avgRating * 10.0) / 10.0 : 0.0)
                .thumbnailUrl(course.getThumbnailUrl())
                .build();
    }

    public FavoriteListResponse toFavoriteListResponse(Long userId, List<Favorite> favorites) {
        return FavoriteListResponse.builder()
                .userId(userId)
                .favorites(favorites.stream().map(this::toFavoriteCourseItem).toList())
                .build();
    }
}
