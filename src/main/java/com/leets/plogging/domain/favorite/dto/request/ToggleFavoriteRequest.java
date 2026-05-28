package com.leets.plogging.domain.favorite.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ToggleFavoriteRequest {

    @NotNull
    private Long userId;
}
