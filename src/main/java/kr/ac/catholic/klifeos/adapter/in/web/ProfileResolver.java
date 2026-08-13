package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.ProfileDashboard;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.UserWebMapper;
import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.usecase.parttime.port.in.CalculateAllowedWorkingHoursUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.GetAvatarUrlsByUserIdsUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.GetMyProfileUseCase;
import kr.ac.catholic.klifeos.core.result.ProfileResult;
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
    @Cacheable(value = "userProfile", key = "#myId")
    public ProfileDashboard profile(@AuthenticationPrincipal Long myId) {
        ProfileResult myProfile = myProfileUseCase.execute(myId);

        return UserWebMapper.toProfileDashboard(myProfile);
    }

    @BatchMapping
    public Map<ProfileDashboard, String> avatarUrl(List<ProfileDashboard> dashboards) {
        List<Long> userIds = dashboards.stream()
                .map(ProfileDashboard::getId)
                .toList();

        Map<Long, String> map = getAvatarUrlsByUserIdsUseCase.execute(userIds);

        //null OK
        Map<ProfileDashboard, String> resultMap = new HashMap<>();
        for (ProfileDashboard p : dashboards) {
            resultMap.put(p, map.get(p.getId()));
        }

        return resultMap;
    }

    @SchemaMapping
    public int allowedWorkingHours(ProfileDashboard dashboard) {
        CalculateWorkingHoursCommand command = new CalculateWorkingHoursCommand(
                dashboard.getVisa(), dashboard.getTopikLevel(), dashboard.getAcademicYear(), dashboard.getCertifiedUniversity()
        );

        return calculateAllowedWorkingHoursUseCase.execute(command);
    }
}
