package kr.ac.catholic.klifeos.core.feature.profile.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.UserAvatar;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.GetAvatarUrlsByUserIdsUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.AvatarUrlCachePort;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserAvatarPort;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@UseCase
@RequiredArgsConstructor
public class GetAvatarUrlsByUserIdsService implements GetAvatarUrlsByUserIdsUseCase {
    private final UserAvatarPort userAvatarPort;
    private final AvatarUrlCachePort avatarUrlCachePort;

    @Override
    public Map<Long, String> execute(List<Long> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return new HashMap<>();
        }

        // 1. Lấy dữ liệu đã có trong Cache
        Map<Long, String> resultMap = avatarUrlCachePort.getCachedAvatars(userIds);

        // 2. Tìm ra những ID chưa có trong Cache (Miss)
        List<Long> missIds = userIds.stream()
                .filter(id -> !resultMap.containsKey(id))
                .toList();

        // 3. Nếu có ID bị miss, gọi DB và cập nhật lại Cache
        if (!missIds.isEmpty()) {
            processCacheMissIds(missIds, resultMap);
        }

        return resultMap;
    }

    private void processCacheMissIds(List<Long> missIds, Map<Long, String> resultMap) {
        List<UserAvatar> avatarsFromDb = userAvatarPort.findAllByUserIds(missIds);
        Map<Long, String> newAvatarsToCache = new HashMap<>();


        for (UserAvatar a : avatarsFromDb) {
            Long userId = a.getUser().getId();
            String avatarUrl = a.getAvatarUrl();

            resultMap.put(userId, avatarUrl);

            if (avatarUrl != null) {
                newAvatarsToCache.put(userId, avatarUrl);
            }
        }

        if (!newAvatarsToCache.isEmpty()) {
            avatarUrlCachePort.cacheAvatars(newAvatarsToCache);
        }
    }
}