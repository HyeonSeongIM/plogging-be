package com.leets.plogging.domain.user.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class UpdateProfileResponse {
    private Long userId;
    private String nickname;
    private String profileImageUrl;
    private String message;
}
