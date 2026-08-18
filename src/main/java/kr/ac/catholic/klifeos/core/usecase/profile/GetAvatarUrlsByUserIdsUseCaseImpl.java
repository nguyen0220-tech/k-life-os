package kr.ac.catholic.klifeos.core.usecase.profile;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.UserAvatar;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.GetAvatarUrlsByUserIdsUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserAvatarPort;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@UseCase
@RequiredArgsConstructor
public class GetAvatarUrlsByUserIdsUseCaseImpl implements GetAvatarUrlsByUserIdsUseCase {
    private final UserAvatarPort userAvatarPort;

    @Override
    public Map<Long, String> execute(List<Long> userIds) {
        List<UserAvatar> avatar = userAvatarPort.findAllByUserIds(userIds);

        Map<Long, String> map = new HashMap<>();
        for (UserAvatar a : avatar) {
            Long userId = a.getUser().getId();
            map.put(userId, a.getAvatarUrl());
        }
        return map;
    }
}