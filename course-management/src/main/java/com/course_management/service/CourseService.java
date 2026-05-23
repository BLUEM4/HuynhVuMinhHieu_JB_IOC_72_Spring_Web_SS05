package com.course_management.service;

import com.course_management.dto.CourseResponse;
import com.course_management.dto.CourseResponseV2;
import com.course_management.dto.PageResponse;
import com.course_management.entity.CourseStatus;
import org.springframework.data.domain.Sort;

public interface CourseService {


    PageResponse<CourseResponseV2> getPagedCoursesByStatusV2(int page, int size, String sortBy, Sort.Direction direction, CourseStatus status);
    PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction);
}