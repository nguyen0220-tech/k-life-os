package kr.ac.catholic.klifeos.adapter.in.web.profile;

import kr.ac.catholic.klifeos.adapter.in.web.profile.dto.UserProfile;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.GetOauth2sLinkedByUserIdsUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.ProfileResult;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.GetAvatarUrlsByUserIdsUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.GetMyProfileUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class ProfileResolver {
    private final GetMyProfileUseCase myProfileUseCase;
    private final GetOauth2sLinkedByUserIdsUseCase getOauth2sLinkedByUserIdsUseCase;
    private final GetAvatarUrlsByUserIdsUseCase getAvatarUrlsByUserIdsUseCase;

    @PreAuthorize("isAuthenticated()")
    @QueryMapping
    public UserProfile profile(@AuthenticationPrincipal Long myId) {
        ProfileResult myProfile = myProfileUseCase.execute(myId);

        return new UserProfile(myProfile);
    }

    @BatchMapping
    public Map<UserProfile, Boolean> oauth2Linked(List<UserProfile> profiles) {
        List<Long> userIds = getUserIds(profiles);

        Map<Long, Boolean> map = getOauth2sLinkedByUserIdsUseCase.execute(userIds);

        Map<UserProfile, Boolean> resultMap = new HashMap<>();
        for (UserProfile p : profiles) {
            resultMap.put(p, map.get(p.getId()));
        }

        return resultMap;
    }

    @BatchMapping
    public Map<UserProfile, String> avatarUrl(List<UserProfile> profiles) {
        List<Long> userIds = getUserIds(profiles);

        Map<Long, String> map = getAvatarUrlsByUserIdsUseCase.execute(userIds);

        //null OK
        Map<UserProfile, String> resultMap = new HashMap<>();
        for (UserProfile p : profiles) {
            resultMap.put(p, map.get(p.getId()));
        }

        return resultMap;
    }

    private List<Long> getUserIds(List<UserProfile> userProfiles) {
        return userProfiles.stream()
                .map(UserProfile::getId)
                .toList();
    }
}
