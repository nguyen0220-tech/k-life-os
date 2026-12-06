package kr.ac.catholic.klifeos.core.feature.maintenance.port.out;

import java.time.LocalDateTime;

public interface CleanupExpiredDataPort {
    void deleteInvalidRefreshToken(LocalDateTime now);

    void deleteUnactiveUser(LocalDateTime expired);
}
