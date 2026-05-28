package com.leets.plogging.domain.user.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoginResponse {
    private Long userId;
    private String nickname;
    private String profileImageUrl;
    private String accessToken;
    private String refreshToken;
    private Boolean isNewUser;
}
