package com.leets.plogging.domain.favorite.service;

import com.leets.plogging.domain.favorite.dto.response.FavoriteListResponse;
import com.leets.plogging.domain.favorite.entity.Favorite;
import com.leets.plogging.domain.favorite.mapper.FavoriteMapper;
import com.leets.plogging.domain.favorite.repository.FavoriteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class FavoriteQueryService {

    private final FavoriteRepository favoriteRepository;
    private final FavoriteMapper favoriteMapper;

    public FavoriteListResponse getFavorites(Long userId) {
        List<Favorite> favorites = favoriteRepository.findByUserIdOrderByIdDesc(userId);
        return favoriteMapper.toFavoriteListResponse(userId, favorites);
    }

    public boolean isFavorite(Long userId, Long courseId) {
        if (userId == null) return false;
        return favoriteRepository.existsByUserIdAndCourseId(userId, courseId);
    }
}
