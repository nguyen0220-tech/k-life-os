package kr.ac.catholic.klifeos.adapter.in.web.dashboard.dto;

import kr.ac.catholic.klifeos.core.domain.constant.CourseType;

public record TodayCourseDTO(
        Long id,
        String courseName,
        Integer credits,
        CourseType type
) {
}
