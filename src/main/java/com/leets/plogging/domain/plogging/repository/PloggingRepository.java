package com.leets.plogging.domain.plogging.repository;

import com.leets.plogging.domain.plogging.entity.Plogging;
import com.leets.plogging.domain.plogging.entity.PloggingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface PloggingRepository extends JpaRepository<Plogging, Long> {

    List<Plogging> findByUserIdAndStatusOrderByStartedAtDesc(Long userId, PloggingStatus status);

    List<Plogging> findByUserIdOrderByStartedAtDesc(Long userId);

    @Query("SELECT p FROM Plogging p WHERE p.user.id = :userId AND p.status = 'COMPLETED' AND p.startedAt >= :from AND p.startedAt <= :to")
    List<Plogging> findWeeklyPloggings(@Param("userId") Long userId,
                                       @Param("from") LocalDateTime from,
                                       @Param("to") LocalDateTime to);

    @Query("SELECT COALESCE(SUM(p.distance), 0) FROM Plogging p WHERE p.user.id = :userId AND p.status = 'COMPLETED'")
    Double sumDistanceByUserId(@Param("userId") Long userId);

    @Query("SELECT COUNT(p) FROM Plogging p WHERE p.user.id = :userId AND p.status = 'COMPLETED'")
    Integer countCompletedByUserId(@Param("userId") Long userId);
}
