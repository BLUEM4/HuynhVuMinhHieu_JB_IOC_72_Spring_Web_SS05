package com.course_management.dto;

import lombok.Data;

@Data
public class CourseResponse {
    private Long id;
    private String title;
    private Double price;
    private String categoryName;
    private String status;
}