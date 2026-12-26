package kr.ac.catholic.klifeos.adapter.out.cache;

import kr.ac.catholic.klifeos.adapter.out.security.RedisKeyPrefix;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.AvatarUrlCachePort;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.core.RedisOperations;
import org.springframework.data.redis.core.SessionCallback;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class AvatarUrlRedisCacheAdapter implements AvatarUrlCachePort {
    private static final long TTL_HOURS = 24;
    private final StringRedisTemplate redisTemplate;

    private String getCacheKey(Long userId) {
        return RedisKeyPrefix.AVATAR_URL.getPrefix() + userId;
    }

    @Override
    public Map<Long, String> getCachedAvatars(List<Long> userIds) {
        List<String> keys = userIds.stream()
                .map(this::getCacheKey)
                .toList();
        List<String> values = redisTemplate.opsForValue().multiGet(keys);

        Map<Long, String> cacheMap = new HashMap<>();
        if (values != null) {
            for (int i = 0; i < userIds.size(); i++) {
                if (values.get(i) != null) {
                    cacheMap.put(userIds.get(i), values.get(i));
                }
            }
        }

        return cacheMap;
    }

    @Override
    public void cacheAvatars(Map<Long, String> avatarsToCache) {
        if (avatarsToCache == null || avatarsToCache.isEmpty()) {
            return;
        }
        redisTemplate.executePipelined(new SessionCallback<>() {
            @Override
            public <K, V> Object execute(@NonNull RedisOperations<K, V> operations) throws DataAccessException {

                // Ép kiểu operations về String, String an toàn vì ta đang dùng StringRedisTemplate
                @SuppressWarnings("unchecked")
                RedisOperations<String, String> stringOps = (RedisOperations<String, String>) operations;

                avatarsToCache.forEach((userId, url) -> {
                    String key = getCacheKey(userId);
                    stringOps.opsForValue().set(key, url, Duration.ofHours(TTL_HOURS));
                });

                // Spring Data Redis yêu cầu hàm này luôn phải return null khi dùng Pipeline
                return null;
            }
        });
    }

    @Override
    public void updateSingleAvatarCache(Long userId, String newAvatarUrl) {
        redisTemplate.opsForValue().set(getCacheKey(userId), newAvatarUrl, Duration.ofHours(TTL_HOURS));
    }
}

/*
    multiGet? Nếu có 50 user, thay vì gọi lệnh GET 50 lần tới Redis,
    multiGet gửi 1 lệnh duy nhất lên Redis yêu cầu lấy 50 cái key này về.
       => Nó trả về một mảng có cùng kích thước và giữ nguyên thứ tự với mảng keys truyền vào.
              Ví dụ truyền keys = [key1, key2, key3].
                Nếu key2 không có trong Redis, kết quả trả về sẽ là values = ["url1", null, "url3"].


    executePipelined và SessionCallback:
        Khi dùng SessionCallback, Spring sẽ gom tất cả các lệnh gọi Redis bên trong hàm execute
        vào chung một phiên kết nối (session) duy nhất.
        Khi nằm trong executePipelined, lệnh set không hề được gửi ngay lên Redis.
        Thay vào đó, nó xếp hàng (queue) trong bộ nhớ.
        Khi vòng lặp kết thúc, Spring sẽ đóng gói toàn bộ hàng đợi đó và gửi 1 "cục" lên Redis.
        Redis nhận được, chạy một lèo, rồi báo kết quả về.
 */