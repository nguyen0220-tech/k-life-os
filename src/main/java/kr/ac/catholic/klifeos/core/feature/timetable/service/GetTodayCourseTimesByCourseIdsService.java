package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.domain.CourseTime;
import kr.ac.catholic.klifeos.core.feature.timetable.mapper.TimetableDomainMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseTimeResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetTodayCourseTimesByCourseIdsUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CourseTimePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetTodayCourseTimesByCourseIdsService implements GetTodayCourseTimesByCourseIdsUseCase {
    private final Clock clock;
    private final CourseTimePort courseTimePort;

    @Override
    public Map<Long, List<CourseTimeResult>> execute(List<Long> courseIds) {
        DayOfWeek today = LocalDate.now(clock).getDayOfWeek();

        List<CourseTime> courseTimes = courseTimePort.getTodayCourseTimesByCourseIds(courseIds, today);
        if (courseTimes.isEmpty()) {
            return Map.of();
        }

        return courseTimes.stream()
                .collect(Collectors.groupingBy(
                        courseTime -> courseTime.getCourse().getId(),
                        Collectors.mapping(TimetableDomainMapper::toCourseTimeResult, Collectors.toList())

                ));
    }
}
