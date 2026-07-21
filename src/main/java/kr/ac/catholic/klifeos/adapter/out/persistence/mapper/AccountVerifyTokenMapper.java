package kr.ac.catholic.klifeos.adapter.out.persistence.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.AccountVerifyTokenJpaEntity;
import kr.ac.catholic.klifeos.core.domain.AccountVerifyToken;

public class AccountVerifyTokenMapper {
    public static AccountVerifyTokenJpaEntity toEntity(AccountVerifyToken domain) {
        AccountVerifyTokenJpaEntity entity = new AccountVerifyTokenJpaEntity();

        entity.setId(domain.getId());
        entity.setVerifyToken(domain.getVerifyToken());
        entity.setExpiryDate(domain.getExpiryDate());
        entity.setRetry(domain.getRetry());
        entity.setCreated(domain.getCreated());

        return entity;
    }

    public static AccountVerifyToken toDomain(AccountVerifyTokenJpaEntity entity) {
        AccountVerifyToken domain = new AccountVerifyToken();

        domain.setId(entity.getId());
        domain.setVerifyToken(entity.getVerifyToken());
        domain.setUser(UserMapper.toDomain(entity.getUser()));
        domain.setExpiryDate(entity.getExpiryDate());
        domain.setRetry(entity.getRetry());
        domain.setCreated(entity.getCreated());

        return domain;
    }
}
