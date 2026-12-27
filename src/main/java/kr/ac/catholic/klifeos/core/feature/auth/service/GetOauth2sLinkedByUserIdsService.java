package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.domain.OAuth2Account;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.GetOauth2sLinkedByUserIdsUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.OAuth2AccountPort;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.OAuth2LinkedCachePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@UseCase
@RequiredArgsConstructor
public class GetOauth2sLinkedByUserIdsService implements GetOauth2sLinkedByUserIdsUseCase {
    private final OAuth2LinkedCachePort oAuth2LinkedCachePort;
    private final OAuth2AccountPort oAuth2AccountPort;

    @Override
    public Map<Long, Boolean> execute(List<Long> userIds) {
        if (userIds == null) {
            return new HashMap<>();
        }

        // 1. Get cache
        Map<Long, Boolean> resultMap = new HashMap<>(
                oAuth2LinkedCachePort.getCachedOauth2sLinked(userIds)
        );

        List<Long> missIds = userIds.stream()
                .filter(id -> !resultMap.containsKey(id))
                .toList();

        if (!missIds.isEmpty()) {
            processCacheMissIds(missIds, resultMap);
        }
        return resultMap;
    }

    private void processCacheMissIds(List<Long> missIds, Map<Long, Boolean> resultMap) {

        List<OAuth2Account> accounts = oAuth2AccountPort.getAllByUserIds(missIds);

        // 1. Khởi tạo tất cả user chưa có trong cache với trạng thái chưa liên kết OAuth2
        Map<Long, Boolean> newLinkedToCache = new HashMap<>();

        for (Long userId : missIds) {
            newLinkedToCache.put(userId, false);
        }

        // 2. Đánh dấu những user có tài khoản OAuth2 là đã liên kết
        for (OAuth2Account account : accounts) {
            newLinkedToCache.put(account.getUser().getId(), true);
        }

        // 3. Lưu cả kết quả đã liên kết và chưa liên kết vào cache
        oAuth2LinkedCachePort.cacheOAuth2s(newLinkedToCache);

        // 4. Gộp kết quả cache miss vào kết quả tổng
        resultMap.putAll(newLinkedToCache);
    }
}
