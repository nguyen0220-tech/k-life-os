package kr.ac.catholic.klifeos.adapter.out.persistence;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.RefreshTokenJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.mapper.RefreshTokenMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataRefreshTokenRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataUserRepository;
import kr.ac.catholic.klifeos.core.domain.RefreshToken;
import kr.ac.catholic.klifeos.core.usecase.port.out.RefreshTokenPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RefreshTokenPersistenceAdapter implements RefreshTokenPort {
    private final SDataRefreshTokenRepository refreshTokenRepository;
    private final SDataUserRepository userRepository;

    @Override
    public Optional<RefreshToken> getByToken(String token) {
        return refreshTokenRepository.findByRefreshTokenWithUser(token)
                .map(RefreshTokenMapper::toDomain);
    }

    @Override
    @Transactional
    public void revokeTokenByUserIdAndDeviceId(Long userId, String deviceId) {
        refreshTokenRepository.revokeByUserIdAndDeviceId(userId, deviceId);
    }

    @Override
    public void save(RefreshToken refreshToken) {
        RefreshTokenJpaEntity entity = new RefreshTokenJpaEntity();

        UserJpaEntity user = userRepository.getReferenceById(refreshToken.getUser().getId());
        entity.setUser(user);
        entity.setRefreshToken(refreshToken.getToken());
        entity.setRevoked(refreshToken.isRevoked());
        entity.setDeviceId(refreshToken.getDeviceId());
        entity.setExpiryDate(refreshToken.getExpiryDate());
        entity.setCreatedAt(refreshToken.getCreateAt());

        refreshTokenRepository.save(entity);
    }

    @Override
    public int deleteByRefreshToken(String refreshToken) {
        return refreshTokenRepository.deleteByRefreshToken(refreshToken);
    }

}
