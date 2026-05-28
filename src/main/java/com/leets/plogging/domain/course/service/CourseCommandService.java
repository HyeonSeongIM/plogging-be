package com.leets.plogging.domain.course.service;

import com.leets.plogging.domain.course.dto.request.CreateCourseRequest;
import com.leets.plogging.domain.course.dto.request.UpdateCourseRequest;
import com.leets.plogging.domain.course.entity.Course;
import com.leets.plogging.domain.course.entity.RoutePoint;
import com.leets.plogging.domain.course.mapper.CourseMapper;
import com.leets.plogging.domain.course.repository.CourseRepository;
import com.leets.plogging.domain.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseCommandService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public Course createCourse(CreateCourseRequest request, User creator) {
        Course course = courseMapper.toEntity(request, creator);
        course = courseRepository.save(course);
        if (request.getRoutePoints() != null && !request.getRoutePoints().isEmpty()) {
            List<RoutePoint> routePoints = courseMapper.toRoutePointEntities(course, request.getRoutePoints());
            course.replaceRoutePoints(routePoints);
        }
        return course;
    }

    public Course updateCourse(Course course, UpdateCourseRequest request) {
        course.update(request.getTitle(), request.getDescription(), request.getAreaName(),
                request.getDistance(), request.getEstimatedTime(), request.getIsPublic());
        if (request.getRoutePoints() != null) {
            List<RoutePoint> routePoints = courseMapper.toRoutePointEntities(course, request.getRoutePoints());
            course.replaceRoutePoints(routePoints);
        }
        return course;
    }

    public void deleteCourse(Course course) {
        courseRepository.delete(course);
    }
}
