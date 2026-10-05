package kr.ac.catholic.klifeos.adapter.out.persistence.auth.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.AccountVerificationJpaEntity;
import kr.ac.catholic.klifeos.core.domain.AccountVerification;

public class AccountVerificationMapper {
    public static AccountVerificationJpaEntity toEntity(AccountVerification domain) {
        AccountVerificationJpaEntity entity = new AccountVerificationJpaEntity();

        entity.setId(domain.getId());
        entity.setCode(domain.getCode());
        entity.setExpiryDate(domain.getExpiryDate());
        entity.setFailedAttempts(domain.getFailedAttempts());
        entity.setCreated(domain.getCreated());

        return entity;
    }

    public static AccountVerification toDomain(AccountVerificationJpaEntity entity) {
        AccountVerification domain = new AccountVerification();

        domain.setId(entity.getId());
        domain.setCode(entity.getCode());
        domain.setUser(UserJpaMapper.toDomain(entity.getUser()));
        domain.setExpiryDate(entity.getExpiryDate());
        domain.setFailedAttempts(entity.getFailedAttempts());
        domain.setCreated(entity.getCreated());

        return domain;
    }
}
