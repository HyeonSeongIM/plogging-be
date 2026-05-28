package com.leets.plogging.domain.plogging.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class EndPloggingResponse {
    private Long ploggingId;
    private Long courseId;
    private String courseName;
    private Double distance;
    private String duration;
    private String trashAmount;
    private String endedAt;
    private String message;
}
