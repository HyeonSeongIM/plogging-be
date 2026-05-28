package com.leets.plogging.domain.user.service;

import com.leets.plogging.domain.user.dto.request.LoginRequest;
import com.leets.plogging.domain.user.dto.request.UpdateProfileRequest;
import com.leets.plogging.domain.user.dto.response.LoginResponse;
import com.leets.plogging.domain.user.dto.response.ProfileResponse;
import com.leets.plogging.domain.user.dto.response.UpdateProfileResponse;
import com.leets.plogging.domain.user.entity.User;
import com.leets.plogging.domain.user.mapper.UserMapper;
import com.leets.plogging.global.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserQueryService userQueryService;
    private final UserCommandService userCommandService;
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
    private final ProfileAggregationService profileAggregationService;

    public LoginResponse login(LoginRequest request) {
        Optional<User> existingUser = userQueryService.findByKakaoId(request.getKakaoId());
        boolean isNewUser = existingUser.isEmpty();
        User user = isNewUser
                ? userCommandService.saveUser(request)
                : existingUser.get();

        String accessToken = jwtUtil.generateAccessToken(user.getId());
        String refreshToken = jwtUtil.generateRefreshToken(user.getId());

        return userMapper.toLoginResponse(user, accessToken, refreshToken, isNewUser);
    }

    @Transactional(readOnly = true)
    public ProfileResponse getProfile(Long userId) {
        User user = userQueryService.findById(userId);
        return profileAggregationService.buildProfileResponse(user);
    }

    public UpdateProfileResponse updateProfile(Long userId, UpdateProfileRequest request) {
        User user = userQueryService.findById(userId);
        userCommandService.updateProfile(userId, request, user);
        return userMapper.toUpdateProfileResponse(user);
    }
}
