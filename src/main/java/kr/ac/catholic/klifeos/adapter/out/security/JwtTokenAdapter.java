package kr.ac.catholic.klifeos.adapter.out.security;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.TokenGeneratorPort;
import kr.ac.catholic.klifeos.infrastructure.security.jwt.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JwtTokenAdapter implements TokenGeneratorPort {
    private final JwtUtils jwtUtils;

    @Override
    public String generateAccessToken(User user, String deviceId) {
        Map<String, Object> claims = new HashMap<>();

        claims.put("userId", user.getId());
        claims.put("username", user.getUsername());
        claims.put("role", "ROLE_" + user.getRole().name());
        claims.put("deviceId", deviceId);

        return jwtUtils.generateAccessToken(user.getUsername(), claims);
    }

    @Override
    public String generateRefreshToken() {

        return UUID.randomUUID().toString();
    }

    @Override
    public String extractDeviceId(String accessToken) {
        return jwtUtils.extractDeviceId(accessToken);
    }
}
