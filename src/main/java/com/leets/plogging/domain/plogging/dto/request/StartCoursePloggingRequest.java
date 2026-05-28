package com.leets.plogging.domain.plogging.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class StartCoursePloggingRequest {

    @NotNull
    private Long userId;
}
