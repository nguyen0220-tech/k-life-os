package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.domain.Course;
import kr.ac.catholic.klifeos.core.feature.timetable.mapper.TimetableDomainMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetCoursesByTimetableIdsUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CoursePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@UseCase
@RequiredArgsConstructor
public class GetCoursesByTimetableIdsUseCaseService implements GetCoursesByTimetableIdsUseCase {
    private final CoursePort coursePort;

    @Override
    public Map<Long, List<CourseResult>> execute(List<Long> timetableIds) {
        List<Course> courses = coursePort.getCoursesByTimetableIds(timetableIds);
        if (courses.isEmpty()) {
            return Map.of();
        }

        return courses.stream()
                .collect(Collectors.groupingBy(
                        course -> course.getTimetable().getId(),
                        Collectors.mapping(TimetableDomainMapper::toCourseResult, Collectors.toList())
                ));
    }
}