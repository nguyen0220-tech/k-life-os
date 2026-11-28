package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.feature.timetable.mapper.TimetableDomainMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TodayCourseResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetTodayCoursesByUserIdUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CoursePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@UseCase
@RequiredArgsConstructor
public class GetTodayCoursesByUserIdService implements GetTodayCoursesByUserIdUseCase {
    private final Clock clock;
    private final CoursePort coursePort;

    @Override
    public List<TodayCourseResult> execute(Long userId) {
        DayOfWeek today = LocalDate.now(clock).getDayOfWeek();
        return coursePort.getTodayCoursesByUserId(userId, today)
                .stream()
                .map(TimetableDomainMapper::toTodayCourseResult)
                .toList();
    }
}
