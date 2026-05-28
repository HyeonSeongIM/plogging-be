package com.leets.plogging.domain.course.service;

import com.leets.plogging.domain.course.dto.request.CreateCourseRequest;
import com.leets.plogging.domain.course.dto.request.SearchCourseRequest;
import com.leets.plogging.domain.course.dto.request.UpdateCourseRequest;
import com.leets.plogging.domain.course.dto.response.*;
import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.course.entity.CourseCategory;
import com.leets.plogging.domain.user.entity.User;
import com.leets.plogging.domain.user.service.UserQueryService;
import com.leets.plogging.global.exception.ErrorCode;
import com.leets.plogging.global.exception.PloggingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseService {

    private final CourseQueryService courseQueryService;
    private final CourseCommandService courseCommandService;
    private final UserQueryService userQueryService;

    @Transactional(readOnly = true)
    public CourseListResponse getRecommendedCourses(String categoryStr, Long userId) {
        CourseCategory category = parseCourseCategory(categoryStr);
        return courseQueryService.getRecommendedCourses(category, userId);
    }

    @Transactional(readOnly = true)
    public MyCourseListResponse getMyCourses(Long userId) {
        return courseQueryService.getMyCourses(userId);
    }

    @Transactional(readOnly = true)
    public CourseDetailResponse getCourseDetail(Long courseId, Long userId) {
        return courseQueryService.getCourseDetail(courseId, userId);
    }

    @Transactional(readOnly = true)
    public MyCourseDetailResponse getMyCourseDetail(Long courseId, Long userId) {
        return courseQueryService.getMyCourseDetail(courseId, userId);
    }

    public CourseCreateResponse createCourse(CreateCourseRequest request) {
        User creator = userQueryService.findById(request.getUserId());
        Course course = courseCommandService.createCourse(request, creator);
        return CourseCreateResponse.builder()
                .courseId(course.getId())
                .message("코스가 생성되었습니다.")
                .build();
    }

    public CourseCreateResponse updateCourse(Long courseId, UpdateCourseRequest request) {
        Course course = courseQueryService.findById(courseId);
        courseCommandService.updateCourse(course, request);
        return CourseCreateResponse.builder()
                .courseId(courseId)
                .message("코스가 수정되었습니다.")
                .build();
    }

    public CourseCreateResponse deleteCourse(Long courseId) {
        Course course = courseQueryService.findById(courseId);
        courseCommandService.deleteCourse(course);
        return CourseCreateResponse.builder()
                .courseId(courseId)
                .message("코스가 삭제되었습니다.")
                .build();
    }

    @Transactional(readOnly = true)
    public SearchCourseResponse searchCourses(SearchCourseRequest request) {
        return courseQueryService.searchCourses(request.getKeyword());
    }

    private CourseCategory parseCourseCategory(String categoryStr) {
        try {
            return CourseCategory.valueOf(categoryStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new PloggingException(ErrorCode.INVALID_INPUT);
        }
    }
}
