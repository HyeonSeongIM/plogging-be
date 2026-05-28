package com.leets.plogging.domain.course.entity;

import com.leets.plogging.domain.user.entity.User;
import com.leets.plogging.global.common.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Course extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_id")
    private User creator;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String areaName;

    private Double distance;

    private Integer estimatedTime;

    @Builder.Default
    private Boolean isPublic = true;

    @Builder.Default
    private Boolean isRecommended = false;

    private String thumbnailUrl;

    @Builder.Default
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("orderIndex ASC")
    private List<RoutePoint> routePoints = new ArrayList<>();

    public void update(String title, String description, String areaName,
                       Double distance, Integer estimatedTime, Boolean isPublic) {
        this.title = title;
        this.description = description;
        this.areaName = areaName;
        this.distance = distance;
        this.estimatedTime = estimatedTime;
        this.isPublic = isPublic;
    }

    public void replaceRoutePoints(List<RoutePoint> newPoints) {
        this.routePoints.clear();
        this.routePoints.addAll(newPoints);
    }
}
