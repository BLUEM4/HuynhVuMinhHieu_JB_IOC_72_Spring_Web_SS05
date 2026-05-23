package com.course_management.controller;

import com.course_management.dto.ApiResponse;
import com.course_management.dto.CourseResponse;
import com.course_management.dto.CourseResponseV2;
import com.course_management.dto.PageResponse;
import com.course_management.entity.CourseStatus;
import com.course_management.service.CourseService;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CourseResponseV2>>> getCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction,
            @RequestParam(defaultValue = "ACTIVE") CourseStatus status
    ) {
        // Gọi hàm V2
        PageResponse<CourseResponseV2> pagedCourses = courseService.getPagedCoursesByStatusV2(page, size, sortBy, direction, status);

        ApiResponse<PageResponse<CourseResponseV2>> response = new ApiResponse<>(true, "Ok", pagedCourses);

        return ResponseEntity.ok(response);
    }
}