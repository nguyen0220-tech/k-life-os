package kr.ac.catholic.klifeos.core.feature.auth.port.out;

import kr.ac.catholic.klifeos.core.domain.RefreshToken;

import java.util.Optional;

public interface RefreshTokenPort {
    Optional<RefreshToken> getByToken(String token);

    void revokeTokenByUserIdAndDeviceId(Long userId, String deviceId);

    void save(RefreshToken refreshToken);

    int deleteByRefreshToken(String refreshToken);
}
