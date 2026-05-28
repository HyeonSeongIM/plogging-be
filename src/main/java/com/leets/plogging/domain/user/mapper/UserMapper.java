package com.leets.plogging.domain.user.mapper;

import com.leets.plogging.domain.user.dto.request.LoginRequest;
import com.leets.plogging.domain.user.dto.response.LoginResponse;
import com.leets.plogging.domain.user.dto.response.UpdateProfileResponse;
import com.leets.plogging.domain.user.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(LoginRequest request) {
        return User.builder()
                .kakaoId(request.getKakaoId())
                .email(request.getEmail())
                .nickname(request.getNickname())
                .profileImageUrl(request.getProfileImageUrl())
                .build();
    }

    public LoginResponse toLoginResponse(User user, String accessToken, String refreshToken, boolean isNewUser) {
        return LoginResponse.builder()
                .userId(user.getId())
                .nickname(user.getNickname())
                .profileImageUrl(user.getProfileImageUrl())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .isNewUser(isNewUser)
                .build();
    }

    public UpdateProfileResponse toUpdateProfileResponse(User user) {
        return UpdateProfileResponse.builder()
                .userId(user.getId())
                .nickname(user.getNickname())
                .profileImageUrl(user.getProfileImageUrl())
                .message("프로필이 수정되었습니다.")
                .build();
    }
}
