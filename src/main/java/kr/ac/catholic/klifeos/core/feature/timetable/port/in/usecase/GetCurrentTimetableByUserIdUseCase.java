package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TimetableResult;

import java.util.Optional;

public interface GetCurrentTimetableByUserIdUseCase {
    Optional<TimetableResult> execute(Long userId);
}
