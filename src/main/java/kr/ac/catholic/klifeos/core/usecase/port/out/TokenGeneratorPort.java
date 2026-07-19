package kr.ac.catholic.klifeos.core.usecase.port.out;

import kr.ac.catholic.klifeos.core.domain.User;

public interface TokenGeneratorPort {
    String generateAccessToken(User user);

    String generateRefreshToken();
}
