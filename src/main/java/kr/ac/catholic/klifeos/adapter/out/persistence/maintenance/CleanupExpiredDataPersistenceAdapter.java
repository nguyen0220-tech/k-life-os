package kr.ac.catholic.klifeos.adapter.out.persistence.maintenance;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataRefreshTokenRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataUserRepository;
import kr.ac.catholic.klifeos.core.feature.maintenance.port.out.CleanupExpiredDataPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class CleanupExpiredDataPersistenceAdapter implements CleanupExpiredDataPort {
    private final SDataRefreshTokenRepository refreshTokenRepository;
    private final SDataUserRepository userRepository;

    @Override
    public void deleteInvalidRefreshToken(LocalDateTime now) {
        refreshTokenRepository.deleteInvalidRefreshToken(now);
    }

    @Override
    public void deleteUnactiveUser(LocalDateTime expired) {
        userRepository.deleteUnactiveUser(expired);
    }
}
