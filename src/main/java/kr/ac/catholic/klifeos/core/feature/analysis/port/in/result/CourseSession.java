package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

import kr.ac.catholic.klifeos.core.domain.constant.CourseType;

import java.time.LocalTime;

public record CourseSession(
        Long timetableId,
        Long courseId,
        String courseName,
        LocalTime startTime,
        LocalTime endTime,
        String location,
        CourseType type
) {
}
