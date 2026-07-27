package kr.ac.catholic.klifeos.adapter.out.persistence.mapperjpa;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.RefreshTokenJpaEntity;
import kr.ac.catholic.klifeos.core.domain.RefreshToken;

public class RefreshTokenMapper {
    public static RefreshToken toDomain(RefreshTokenJpaEntity entity) {
        RefreshToken domain = new RefreshToken();

        domain.setUser(UserJpaMapper.toDomain(entity.getUser()));
        domain.setToken(entity.getRefreshToken());
        domain.setDeviceId(entity.getDeviceId());
        domain.setRevoked(entity.isRevoked());
        domain.setExpiryDate(entity.getExpiryDate());
        domain.setCreateAt(entity.getCreatedAt());

        return domain;
    }
}
