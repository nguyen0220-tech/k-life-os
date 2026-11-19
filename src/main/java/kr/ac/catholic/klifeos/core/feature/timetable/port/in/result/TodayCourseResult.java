package kr.ac.catholic.klifeos.core.feature.timetable.port.in.result;

import kr.ac.catholic.klifeos.core.domain.constant.CourseType;

public record TodayCourseResult(
        Long id,
        String courseName,
        Integer credits,
        CourseType type
) {
}
