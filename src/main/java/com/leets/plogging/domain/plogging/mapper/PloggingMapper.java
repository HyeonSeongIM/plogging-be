package com.leets.plogging.domain.plogging.mapper;

import com.leets.plogging.domain.plogging.dto.response.*;
import com.leets.plogging.domain.plogging.entity.Plogging;
import com.leets.plogging.global.util.DurationFormatter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;

@Component
@RequiredArgsConstructor
public class PloggingMapper {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    private final DurationFormatter durationFormatter;

    public StartFreePloggingResponse toStartFreePloggingResponse(Plogging plogging) {
        return StartFreePloggingResponse.builder()
                .ploggingId(plogging.getId())
                .mode(plogging.getMode().name())
                .status(plogging.getStatus().name())
                .startedAt(plogging.getStartedAt().format(DATETIME_FORMATTER))
                .build();
    }

    public EndPloggingResponse toEndPloggingResponse(Plogging plogging) {
        String courseName = plogging.getCourse() != null ? plogging.getCourse().getTitle() : null;
        Long courseId = plogging.getCourse() != null ? plogging.getCourse().getId() : null;
        return EndPloggingResponse.builder()
                .ploggingId(plogging.getId())
                .courseId(courseId)
                .courseName(courseName)
                .distance(plogging.getDistance())
                .duration(durationFormatter.format(plogging.getDurationSeconds()))
                .trashAmount(plogging.getTrashAmountValue() + plogging.getTrashAmountUnit())
                .endedAt(plogging.getEndedAt().format(DATETIME_FORMATTER))
                .message("플로깅이 저장되었습니다.")
                .build();
    }

    public PloggingHistoryResponse.PloggingRecord toPloggingRecord(Plogging plogging) {
        String courseName = plogging.getCourse() != null ? plogging.getCourse().getTitle() : "자유 플로깅";
        return PloggingHistoryResponse.PloggingRecord.builder()
                .ploggingId(plogging.getId())
                .date(plogging.getStartedAt().format(DATE_FORMATTER))
                .courseName(courseName)
                .distance(plogging.getDistance())
                .duration(durationFormatter.format(plogging.getDurationSeconds()))
                .trashAmount(formatTrashAmount(plogging))
                .build();
    }

    public HomeResponse.RecentActivity toRecentActivity(Plogging plogging) {
        String courseName = plogging.getCourse() != null ? plogging.getCourse().getTitle() : "자유 플로깅";
        return HomeResponse.RecentActivity.builder()
                .ploggingId(plogging.getId())
                .courseName(courseName)
                .date(plogging.getStartedAt().format(DATE_FORMATTER))
                .distance(plogging.getDistance())
                .duration(durationFormatter.format(plogging.getDurationSeconds()))
                .trashAmount(formatTrashAmount(plogging))
                .build();
    }

    private String formatTrashAmount(Plogging plogging) {
        if (plogging.getTrashAmountValue() == null) return null;
        return plogging.getTrashAmountValue() + (plogging.getTrashAmountUnit() != null ? plogging.getTrashAmountUnit() : "");
    }
}
