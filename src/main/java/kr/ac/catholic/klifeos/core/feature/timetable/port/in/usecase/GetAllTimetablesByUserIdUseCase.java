package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TimetableResult;

import java.util.List;

public interface GetAllTimetablesByUserIdUseCase {
    List<TimetableResult> execute(Long userId);
}
