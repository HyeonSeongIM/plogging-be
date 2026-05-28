package com.leets.plogging.domain.user.controller;

import com.leets.plogging.domain.user.dto.request.LoginRequest;
import com.leets.plogging.domain.user.dto.request.UpdateProfileRequest;
import com.leets.plogging.domain.user.dto.response.LoginResponse;
import com.leets.plogging.domain.user.dto.response.ProfileResponse;
import com.leets.plogging.domain.user.dto.response.UpdateProfileResponse;
import com.leets.plogging.domain.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<ProfileResponse> getProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getProfile(userId));
    }

    @PutMapping("/profile/{userId}")
    public ResponseEntity<UpdateProfileResponse> updateProfile(
            @PathVariable Long userId,
            @Valid @RequestBody UpdateProfileRequest request) {
        return ResponseEntity.ok(userService.updateProfile(userId, request));
    }
}
