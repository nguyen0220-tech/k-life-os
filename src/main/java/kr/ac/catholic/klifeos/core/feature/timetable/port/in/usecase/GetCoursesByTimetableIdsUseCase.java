package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseResult;

import java.util.List;
import java.util.Map;

public interface GetCoursesByTimetableIdsUseCase {
    Map<Long, List<CourseResult>> execute(List<Long> timetableIds);
}
