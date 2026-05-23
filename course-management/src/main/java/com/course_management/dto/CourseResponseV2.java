package com.course_management.dto;

import com.course_management.entity.CourseStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseV2 {
    private Long id;
    private String title;
    private CourseStatus status;



}