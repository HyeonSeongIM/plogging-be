package com.leets.plogging.domain.plogging.service;

import com.leets.plogging.domain.plogging.dto.response.HomeResponse;
import com.leets.plogging.domain.plogging.dto.response.PloggingHistoryResponse;
import com.leets.plogging.domain.plogging.entity.Plogging;
import com.leets.plogging.domain.plogging.entity.PloggingStatus;
import com.leets.plogging.domain.plogging.mapper.PloggingMapper;
import com.leets.plogging.domain.plogging.repository.PloggingRepository;
import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import com.leets.plogging.global.util.DurationFormatter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PloggingQueryService {

    private final PloggingRepository ploggingRepository;
    private final PloggingMapper ploggingMapper;
    private final DurationFormatter durationFormatter;

    public PloggingHistoryResponse getHistory(Long userId) {
        List<Plogging> ploggings = ploggingRepository.findByUserIdAndStatusOrderByStartedAtDesc(
                userId, PloggingStatus.COMPLETED);
        return PloggingHistoryResponse.builder()
                .records(ploggings.stream().map(ploggingMapper::toPloggingRecord).toList())
                .build();
    }

    public HomeResponse.WeeklySummary getWeeklySummary(Long userId) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime weekStart = now.with(DayOfWeek.MONDAY).toLocalDate().atStartOfDay();
        List<Plogging> weekly = ploggingRepository.findWeeklyPloggings(userId, weekStart, now);

        double totalDistance = weekly.stream()
                .mapToDouble(p -> p.getDistance() != null ? p.getDistance() : 0.0)
                .sum();
        double totalTrash = weekly.stream()
                .mapToDouble(p -> durationFormatter.parseLowerBound(p.getTrashAmountValue()))
                .sum();

        return HomeResponse.WeeklySummary.builder()
                .distance(Math.round(totalDistance * 10.0) / 10.0)
                .ploggingCount(weekly.size())
                .trashAmount((int) totalTrash + "L")
                .build();
    }

    public List<HomeResponse.RecentActivity> getRecentActivities(Long userId) {
        return ploggingRepository.findByUserIdOrderByStartedAtDesc(userId).stream()
                .limit(5)
                .map(ploggingMapper::toRecentActivity)
                .toList();
    }

    public ProfileSummary getProfileSummary(Long userId) {
        Double totalDistance = ploggingRepository.sumDistanceByUserId(userId);
        Integer totalCount = ploggingRepository.countCompletedByUserId(userId);
        List<Plogging> all = ploggingRepository.findByUserIdAndStatusOrderByStartedAtDesc(userId, PloggingStatus.COMPLETED);
        double totalTrash = all.stream()
                .mapToDouble(p -> durationFormatter.parseLowerBound(p.getTrashAmountValue()))
                .sum();
        return new ProfileSummary(totalDistance != null ? totalDistance : 0.0,
                totalCount != null ? totalCount : 0,
                (int) totalTrash + "L");
    }

    public List<PloggingHistoryResponse.PloggingRecord> getActivityRecords(Long userId) {
        return ploggingRepository.findByUserIdAndStatusOrderByStartedAtDesc(userId, PloggingStatus.COMPLETED)
                .stream()
                .limit(10)
                .map(ploggingMapper::toPloggingRecord)
                .toList();
    }

    public Plogging findById(Long ploggingId) {
        return ploggingRepository.findById(ploggingId)
                .orElseThrow(() -> new PloggingException(ErrorCode.PLOGGING_NOT_FOUND));
    }

    public record ProfileSummary(Double totalDistance, Integer totalCount, String totalTrashAmount) {}
}
