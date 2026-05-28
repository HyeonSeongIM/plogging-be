package com.leets.plogging.domain.user.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class LoginRequest {

    @NotBlank
    private String kakaoId;

    private String email;

    @NotBlank
    private String nickname;

    private String profileImageUrl;
}
