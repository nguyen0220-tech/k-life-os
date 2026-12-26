package kr.ac.catholic.klifeos.core.feature.auth.port.out;

import java.util.List;
import java.util.Map;

public interface OAuth2LinkedCachePort {
    Map<Long, Boolean> getCachedOauth2sLinked(List<Long> userIds);

    void cacheOAuth2s(Map<Long, Boolean> oauth2sToCache);

}
