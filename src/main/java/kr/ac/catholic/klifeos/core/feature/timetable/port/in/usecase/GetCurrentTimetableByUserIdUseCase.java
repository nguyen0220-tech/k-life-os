package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TimetableResult;

public interface GetCurrentTimetableByUserIdUseCase {
    TimetableResult execute(Long userId);
}
