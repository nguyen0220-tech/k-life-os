package kr.ac.catholic.klifeos.adapter.in.web.timetable;

import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.CourseDTO;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.CourseTimeDTO;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.TimetableDTO;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.mapper.TimetableWebMapper;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseTimeResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetCourseTimesByCourseIdUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetCoursesByTimetableIdsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class CourseResolver {
    private final GetCoursesByTimetableIdsUseCase getCoursesByTimetableIdsUseCase;
    private final GetCourseTimesByCourseIdUseCase getCourseTimesByCourseIdUseCase;

    @BatchMapping(typeName = "Timetable")
    public Map<TimetableDTO, List<CourseDTO>> courses(List<TimetableDTO> timetables) {
        List<Long> timetableIds = timetables.stream()
                .map(TimetableDTO::getId)
                .toList();

        Map<Long, List<CourseResult>> map = getCoursesByTimetableIdsUseCase.execute(timetableIds);

        return timetables.stream()
                .collect(Collectors.toMap(
                        t -> t,
                        timetable -> map.getOrDefault(timetable.getId(), List.of())
                                .stream()
                                .map(TimetableWebMapper::toCourseDTO)
                                .toList()
                ));
    }

    @BatchMapping(typeName = "Course")
    public Map<CourseDTO, List<CourseTimeDTO>> courseTimes(List<CourseDTO> courses) {
        List<Long> courseIds = courses.stream()
                .map(CourseDTO::getId)
                .toList();

        Map<Long, List<CourseTimeResult>> map = getCourseTimesByCourseIdUseCase.execute(courseIds);

        return courses.stream()
                .collect(Collectors.toMap(
                        c -> c,
                        course -> map.getOrDefault(course.getId(), List.of())
                                .stream()
                                .map(TimetableWebMapper::toCourseTimeDTO)
                                .toList()
                ));
    }
}
