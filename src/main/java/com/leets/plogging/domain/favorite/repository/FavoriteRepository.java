package com.leets.plogging.domain.favorite.repository;

import com.leets.plogging.domain.favorite.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    Optional<Favorite> findByUserIdAndCourseId(Long userId, Long courseId);

    List<Favorite> findByUserIdOrderByIdDesc(Long userId);

    boolean existsByUserIdAndCourseId(Long userId, Long courseId);
}
