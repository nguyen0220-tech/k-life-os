package kr.ac.catholic.klifeos.adapter.in.web.profile;

import kr.ac.catholic.klifeos.adapter.in.web.profile.dto.UserDashboard;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WeeklyWokHoursResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.CalculateAllowedWorkingHoursUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.GetAvatarUrlsByUserIdsUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.GetMyProfileUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.ProfileResult;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class ProfileResolver {
    private final GetMyProfileUseCase myProfileUseCase;
    private final GetAvatarUrlsByUserIdsUseCase getAvatarUrlsByUserIdsUseCase;
    private final CalculateAllowedWorkingHoursUseCase calculateAllowedWorkingHoursUseCase;

    @QueryMapping
    @Cacheable(value = "userProfile", key = "#myId", cacheManager = "redisCacheManager")
    public UserDashboard profile(@AuthenticationPrincipal Long myId) {
        ProfileResult myProfile = myProfileUseCase.execute(myId);

        return new UserDashboard(myProfile);
    }

    @BatchMapping
    public Map<UserDashboard, String> avatarUrl(List<UserDashboard> dashboards) {
        List<Long> userIds = dashboards.stream()
                .map(UserDashboard::getId)
                .toList();

        Map<Long, String> map = getAvatarUrlsByUserIdsUseCase.execute(userIds);

        //null OK
        Map<UserDashboard, String> resultMap = new HashMap<>();
        for (UserDashboard p : dashboards) {
            resultMap.put(p, map.get(p.getId()));
        }

        return resultMap;
    }

    @SchemaMapping
    public WeeklyWokHoursResult weeklyWorkHours(UserDashboard dashboard) {
        CalculateWorkingHoursCommand command = new CalculateWorkingHoursCommand(
                dashboard.getId(), dashboard.getVisa(), dashboard.getTopikLevel(),
                dashboard.getAcademicYear(), dashboard.getCertifiedUniversity()
        );

        return calculateAllowedWorkingHoursUseCase.execute(command);
    }
}
