package com.leets.plogging.domain.favorite.controller;

import com.leets.plogging.domain.favorite.dto.request.ToggleFavoriteRequest;
import com.leets.plogging.domain.favorite.dto.response.FavoriteListResponse;
import com.leets.plogging.domain.favorite.dto.response.ToggleFavoriteResponse;
import com.leets.plogging.domain.favorite.service.FavoriteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    @GetMapping("/list/{userId}/recommend")
    public ResponseEntity<FavoriteListResponse> getFavorites(@PathVariable Long userId) {
        return ResponseEntity.ok(favoriteService.getFavorites(userId));
    }

    @PostMapping("/recommend/{courseId}")
    public ResponseEntity<ToggleFavoriteResponse> toggleFavorite(@PathVariable Long courseId,
                                                                   @Valid @RequestBody ToggleFavoriteRequest request) {
        return ResponseEntity.ok(favoriteService.toggle(courseId, request));
    }
}
