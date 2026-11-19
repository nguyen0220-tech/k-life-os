package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseTimeResult;

import java.util.List;
import java.util.Map;

public interface GetTodayCourseTimesByCourseIdsUseCase {
    Map<Long, List<CourseTimeResult>> execute(List<Long> courseIds);
}
