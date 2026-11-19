package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TodayCourseResult;

import java.util.List;

public interface GetTodayCoursesByUserIdUseCase {
    List<TodayCourseResult> execute(Long userId);
}
