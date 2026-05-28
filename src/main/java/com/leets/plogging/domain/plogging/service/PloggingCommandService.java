package com.leets.plogging.domain.plogging.service;

import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.plogging.dto.request.EndPloggingRequest;
import com.leets.plogging.domain.plogging.entity.Plogging;
import com.leets.plogging.domain.plogging.entity.PloggingMode;
import com.leets.plogging.domain.plogging.entity.TrashBagType;
import com.leets.plogging.domain.plogging.repository.PloggingRepository;
import com.leets.plogging.domain.user.entity.User;
import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class PloggingCommandService {

    private final PloggingRepository ploggingRepository;

    public Plogging startFree(User user) {
        return ploggingRepository.save(Plogging.builder()
                .user(user)
                .mode(PloggingMode.FREE)
                .startedAt(LocalDateTime.now())
                .build());
    }

    public Plogging startCourse(User user, Course course) {
        return ploggingRepository.save(Plogging.builder()
                .user(user)
                .course(course)
                .mode(PloggingMode.COURSE)
                .startedAt(LocalDateTime.now())
                .build());
    }

    public Plogging endPlogging(Plogging plogging, EndPloggingRequest request) {
        if (plogging.getStatus() == com.leets.plogging.domain.plogging.entity.PloggingStatus.COMPLETED) {
            throw new PloggingException(ErrorCode.PLOGGING_ALREADY_ENDED);
        }
        TrashBagType trashBagType;
        try {
            trashBagType = TrashBagType.valueOf(request.getTrashBagType().toUpperCase());
        } catch (IllegalArgumentException e) {
            trashBagType = TrashBagType.STANDARD;
        }
        plogging.complete(request.getDistance(), request.getDurationSeconds(),
                trashBagType, request.getTrashAmountValue(), request.getTrashAmountUnit());
        return plogging;
    }
}
