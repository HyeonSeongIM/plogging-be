package com.leets.plogging.domain.plogging.dto.request;

import com.leets.plogging.domain.plogging.entity.PloggingMode;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class StartFreePloggingRequest {

    @NotNull
    private Long userId;

    private PloggingMode mode = PloggingMode.FREE;
}
