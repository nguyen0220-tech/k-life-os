package kr.ac.catholic.klifeos.core.usecase.port.out;

import kr.ac.catholic.klifeos.core.domain.RefreshToken;

public interface RefreshTokenPort {
    void revokeTokenByUserIdAndDeviceId(Long userId, String deviceId);

    void save(RefreshToken refreshToken);
}
