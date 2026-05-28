package com.leets.plogging.domain.plogging.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class PloggingHistoryResponse {

    private List<PloggingRecord> records;

    @Getter
    @Builder
    public static class PloggingRecord {
        private Long ploggingId;
        private String date;
        private String courseName;
        private Double distance;
        private String duration;
        private String trashAmount;
    }
}
