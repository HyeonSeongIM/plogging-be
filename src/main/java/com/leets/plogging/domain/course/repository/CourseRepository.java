package com.leets.plogging.domain.course.repository;

import com.leets.plogging.domain.course.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCreatorIdOrderByCreatedAtDesc(Long creatorId);

    List<Course> findByIsRecommendedTrueAndIsPublicTrueOrderByCreatedAtDesc();

    @Query("SELECT c FROM Course c WHERE c.isRecommended = true AND c.isPublic = true ORDER BY (SELECT AVG(r.rating) FROM Review r WHERE r.course = c) DESC NULLS LAST")
    List<Course> findRecommendedOrderByRatingDesc();

    @Query("SELECT c FROM Course c WHERE c.isRecommended = true AND c.isPublic = true ORDER BY c.distance ASC")
    List<Course> findRecommendedOrderByDistanceAsc();

    @Query("SELECT c FROM Course c WHERE c.isPublic = true AND (LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(c.areaName) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Course> searchByKeyword(@Param("keyword") String keyword);
}
