package com.course_management.service;

import com.course_management.dto.CourseResponse;
import com.course_management.dto.CourseResponseV2;
import com.course_management.dto.PageResponse;
import com.course_management.entity.Course;
import com.course_management.entity.CourseStatus;
import com.course_management.repository.CourseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public PageResponse<CourseResponseV2> getPagedCoursesByStatusV2(int page, int size, String sortBy, Sort.Direction direction, CourseStatus status) {
        if (page < 0) page = 0;
        if (sortBy == null || sortBy.trim().isEmpty()) sortBy = "id";

        Sort sort = Sort.by(direction, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        // 1. Gọi trực tiếp hàm V2 từ Repository
        // Nhờ chữ "new" trong @Query, kết quả trả về đã tự là Page<CourseResponseV2>
        Page<CourseResponseV2> dtoPage = courseRepository.findAllByStatusV2(status, pageable);

        // 2. Không cần chạy qua hàm .map() thủ công nữa, đóng gói trả về luôn
        return new PageResponse<>(
                dtoPage.getContent(),
                dtoPage.getNumber(),
                dtoPage.getSize(),
                (int) dtoPage.getTotalElements(),
                dtoPage.getTotalPages(),
                dtoPage.isLast()
        );
    }

    @Override
    public PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {
        Sort sort = Sort.by(direction, (sortBy == null || sortBy.trim().isEmpty()) ? "id" : sortBy);
        Pageable pageable = PageRequest.of(Math.max(0, page), size, sort);
        Page<Course> coursePage = courseRepository.findAll(pageable);
        Page<CourseResponse> dtoPage = coursePage.map(this::mapToResponse);
        return new PageResponse<>(dtoPage.getContent(), dtoPage.getNumber(), dtoPage.getSize(), (int) dtoPage.getTotalElements(), dtoPage.getTotalPages(), dtoPage.isLast());
    }


    // Hàm phụ trợ giúp chuyển đổi Entity -> DTO
    private CourseResponse mapToResponse(Course course) {
        CourseResponse response = new CourseResponse();
        response.setId(course.getId());
        response.setTitle(course.getTitle());
        response.setPrice(course.getPrice());

        if (course.getCategory() != null) {
            response.setCategoryName(course.getCategory().getName());
        }

        if (course.getStatus() != null) {
            response.setStatus(course.getStatus().name());
        }

        return response;
    }
}