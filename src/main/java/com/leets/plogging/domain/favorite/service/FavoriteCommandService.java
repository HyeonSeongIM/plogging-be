package com.leets.plogging.domain.favorite.service;

import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.favorite.entity.Favorite;
import com.leets.plogging.domain.favorite.repository.FavoriteRepository;
import com.leets.plogging.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class FavoriteCommandService {

    private final FavoriteRepository favoriteRepository;

    public boolean toggle(User user, Course course) {
        Optional<Favorite> existing = favoriteRepository.findByUserIdAndCourseId(user.getId(), course.getId());
        if (existing.isPresent()) {
            favoriteRepository.delete(existing.get());
            return false;
        } else {
            favoriteRepository.save(Favorite.builder().user(user).course(course).build());
            return true;
        }
    }
}
