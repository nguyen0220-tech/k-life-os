package kr.ac.catholic.klifeos.core.usecase.profile.port.out;

import java.util.List;
import java.util.Map;

public interface AvatarUrlCachePort {
    Map<Long, String> getCachedAvatars(List<Long> userIds);

    void cacheAvatars(Map<Long, String> avatarsToCache);

    void updateSingleAvatarCache(Long userId, String newAvatarUrl);
}
