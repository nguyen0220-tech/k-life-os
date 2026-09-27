package kr.ac.catholic.klifeos.core.usecase.auth.port.out;

import kr.ac.catholic.klifeos.core.domain.User;

public interface TokenGeneratorPort {
    String generateAccessToken(User user, String deviceId);

    String generateRefreshToken();

    String extractDeviceId(String accessToken);
}
