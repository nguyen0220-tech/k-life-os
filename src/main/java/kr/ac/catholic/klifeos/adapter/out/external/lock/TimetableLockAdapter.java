package kr.ac.catholic.klifeos.adapter.out.external.lock;

import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetableLockPort;
import lombok.RequiredArgsConstructor;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class TimetableLockAdapter implements TimetableLockPort {

    private final RedissonClient redissonClient;

    private String getLockKey(Long userId) {
        return "lock:timetable:create:" + userId;
    }

    @Override
    public boolean tryLock(Long userId) {
        RLock lock = redissonClient.getLock(getLockKey(userId));

        // Không chờ, sử dụng Watchdog
        return lock.tryLock();
    }

    @Override
    public void unlock(Long userId) {
        RLock lock = redissonClient.getLock(getLockKey(userId));

        if (lock.isHeldByCurrentThread()) {
            lock.unlock();
        }
    }
}
