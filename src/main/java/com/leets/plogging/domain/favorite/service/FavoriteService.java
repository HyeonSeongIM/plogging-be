package com.leets.plogging.domain.favorite.service;

import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.course.repository.CourseRepository;
import com.leets.plogging.domain.favorite.dto.request.ToggleFavoriteRequest;
import com.leets.plogging.domain.favorite.dto.response.FavoriteListResponse;
import com.leets.plogging.domain.favorite.dto.response.ToggleFavoriteResponse;
import com.leets.plogging.domain.user.entity.User;
import com.leets.plogging.domain.user.service.UserQueryService;
import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class FavoriteService {

    private final FavoriteQueryService favoriteQueryService;
    private final FavoriteCommandService favoriteCommandService;
    private final UserQueryService userQueryService;
    private final CourseRepository courseRepository;

    @Transactional(readOnly = true)
    public FavoriteListResponse getFavorites(Long userId) {
        return favoriteQueryService.getFavorites(userId);
    }

    public ToggleFavoriteResponse toggle(Long courseId, ToggleFavoriteRequest request) {
        User user = userQueryService.findById(request.getUserId());
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new PloggingException(ErrorCode.COURSE_NOT_FOUND));
        boolean isFavorite = favoriteCommandService.toggle(user, course);
        return ToggleFavoriteResponse.builder()
                .courseId(courseId)
                .isFavorite(isFavorite)
                .message(isFavorite ? "즐겨찾기에 추가되었습니다." : "즐겨찾기에서 해제되었습니다.")
                .build();
    }
}
