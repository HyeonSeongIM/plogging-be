package com.leets.plogging.domain.plogging.entity;

import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ploggings")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Plogging {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PloggingMode mode;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private PloggingStatus status = PloggingStatus.IN_PROGRESS;

    private Double distance;

    private Integer durationSeconds;

    @Enumerated(EnumType.STRING)
    private TrashBagType trashBagType;

    private String trashAmountValue;

    private String trashAmountUnit;

    @Column(nullable = false)
    private LocalDateTime startedAt;

    private LocalDateTime endedAt;

    public void complete(Double distance, Integer durationSeconds,
                         TrashBagType trashBagType, String trashAmountValue,
                         String trashAmountUnit) {
        this.distance = distance;
        this.durationSeconds = durationSeconds;
        this.trashBagType = trashBagType;
        this.trashAmountValue = trashAmountValue;
        this.trashAmountUnit = trashAmountUnit;
        this.status = PloggingStatus.COMPLETED;
        this.endedAt = LocalDateTime.now();
    }
}
