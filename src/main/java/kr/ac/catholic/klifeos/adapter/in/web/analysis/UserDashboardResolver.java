package kr.ac.catholic.klifeos.adapter.in.web.analysis;

import kr.ac.catholic.klifeos.adapter.in.web.analysis.dto.UserDashboard;
import kr.ac.catholic.klifeos.adapter.in.web.analysis.mapper.UserDashboardMapper;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.result.WeekSchedule;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.usecase.AnalyseWeekScheduleUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.GetMyProfileUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class UserDashboardResolver {
    private final GetMyProfileUseCase getMyProfileUseCase;
    private final AnalyseWeekScheduleUseCase analyseWeekScheduleUseCase;

    @PreAuthorize("isAuthenticated()")
    @QueryMapping
    public UserDashboard myDashboard(@AuthenticationPrincipal Long userId) {
        return UserDashboardMapper.toDashboard(getMyProfileUseCase.execute(userId));
    }

    @SchemaMapping
    public WeekSchedule week(UserDashboard dashboard) {
        CalculateWorkingHoursCommand command = new CalculateWorkingHoursCommand(
                dashboard.getId(),
                dashboard.getVisaRemainingDays(),
                dashboard.getTopikRemainingDays(),
                dashboard.getVisa(),
                dashboard.getTopikLevel(),
                dashboard.getAcademicYear(),
                dashboard.getCertifiedUniversity()
        );

        return analyseWeekScheduleUseCase.execute(command);
    }
}
