package com.leets.plogging.domain.course.controller;

import com.leets.plogging.domain.course.dto.request.CreateCourseRequest;
import com.leets.plogging.domain.course.dto.request.SearchCourseRequest;
import com.leets.plogging.domain.course.dto.request.UpdateCourseRequest;
import com.leets.plogging.domain.course.dto.response.*;
import com.leets.plogging.domain.course.service.CourseService;
import com.leets.plogging.global.auth.CurrentUserId;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @GetMapping("/list/recommend/{courseCategory}")
    public ResponseEntity<CourseListResponse> getRecommendedCourses(
            @PathVariable String courseCategory,
            @CurrentUserId(required = false) Long userId) {
        return ResponseEntity.ok(courseService.getRecommendedCourses(courseCategory, userId));
    }

    @GetMapping("/list/{userId}")
    public ResponseEntity<MyCourseListResponse> getMyCourses(@PathVariable Long userId) {
        return ResponseEntity.ok(courseService.getMyCourses(userId));
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<CourseDetailResponse> getCourseDetail(
            @PathVariable Long courseId,
            @CurrentUserId(required = false) Long userId) {
        return ResponseEntity.ok(courseService.getCourseDetail(courseId, userId));
    }

    @GetMapping("/{courseId}/{userId}")
    public ResponseEntity<MyCourseDetailResponse> getMyCourseDetail(
            @PathVariable Long courseId,
            @PathVariable Long userId) {
        return ResponseEntity.ok(courseService.getMyCourseDetail(courseId, userId));
    }

    @PostMapping
    public ResponseEntity<CourseCreateResponse> createCourse(@Valid @RequestBody CreateCourseRequest request) {
        return ResponseEntity.ok(courseService.createCourse(request));
    }

    @PutMapping("/{courseId}")
    public ResponseEntity<CourseCreateResponse> updateCourse(
            @PathVariable Long courseId,
            @Valid @RequestBody UpdateCourseRequest request) {
        return ResponseEntity.ok(courseService.updateCourse(courseId, request));
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<CourseCreateResponse> deleteCourse(@PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.deleteCourse(courseId));
    }

    @PostMapping("/search")
    public ResponseEntity<SearchCourseResponse> searchCourses(@RequestBody SearchCourseRequest request) {
        return ResponseEntity.ok(courseService.searchCourses(request));
    }
}
