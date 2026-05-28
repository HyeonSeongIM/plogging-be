package com.leets.plogging.domain.plogging.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StartFreePloggingResponse {
    private Long ploggingId;
    private String mode;
    private String status;
    private String startedAt;
}
