package com.leets.plogging.domain.course.repository;

import com.leets.plogging.domain.course.entity.RoutePoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoutePointRepository extends JpaRepository<RoutePoint, Long> {
    List<RoutePoint> findByCourseIdOrderByOrderIndexAsc(Long courseId);
}
