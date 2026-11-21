package kr.ac.catholic.klifeos.adapter.in.web.dashboard;

import kr.ac.catholic.klifeos.adapter.in.web.dashboard.dto.TodayCourseDTO;
import kr.ac.catholic.klifeos.adapter.in.web.dashboard.dto.UserDashboard;
import kr.ac.catholic.klifeos.adapter.in.web.dashboard.mapeer.UserDashboardMapper;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.CourseTimeDTO;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.mapper.TimetableWebMapper;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.GetMyProfileUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseTimeResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetTodayCourseTimesByCourseIdsUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.GetTodayCoursesByUserIdUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WeeklyWokHoursResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.CalculateAllowedWorkingHoursUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class UserDashboardResolver {
    private final GetMyProfileUseCase getMyProfileUseCase;
    private final CalculateAllowedWorkingHoursUseCase calculateAllowedWorkingHoursUseCase;
    private final GetTodayCoursesByUserIdUseCase getTodayCoursesByUserIdUseCase;
    private final GetTodayCourseTimesByCourseIdsUseCase getTodayCourseTimesByCourseIdsUseCase;

    @PreAuthorize("isAuthenticated()")
    @QueryMapping
    public UserDashboard myDashboard(@AuthenticationPrincipal Long userId) {
        return UserDashboardMapper.toDashboard(getMyProfileUseCase.execute(userId));
    }

    @SchemaMapping
    public WeeklyWokHoursResult weeklyWorkHours(UserDashboard dashboard) {
        CalculateWorkingHoursCommand command = new CalculateWorkingHoursCommand(
                dashboard.getId(),
                dashboard.getVisa(),
                dashboard.getTopikLevel(),
                dashboard.getAcademicYear(),
                dashboard.getCertifiedUniversity()
        );

        return calculateAllowedWorkingHoursUseCase.execute(command);
    }

    @SchemaMapping
    public List<TodayCourseDTO> todayCourses(UserDashboard dashboard) {
        Long userId = dashboard.getId();

        return getTodayCoursesByUserIdUseCase.execute(userId)
                .stream()
                .map(UserDashboardMapper::todayCourseDTO)
                .toList();
    }

    @BatchMapping(typeName = "TodayCourse")
    public Map<TodayCourseDTO, List<CourseTimeDTO>> courseTimes(List<TodayCourseDTO> todayCourses) {
        List<Long> courseIds = todayCourses.stream()
                .map(TodayCourseDTO::id)
                .toList();

        Map<Long, List<CourseTimeResult>> map = getTodayCourseTimesByCourseIdsUseCase.execute(courseIds);

        return todayCourses.stream()
                .collect(Collectors.toMap(
                        c -> c,
                        course -> map.getOrDefault(course.id(), List.of())
                                .stream()
                                .map(TimetableWebMapper::toCourseTimeDTO)
                                .toList()
                ));
    }
}
