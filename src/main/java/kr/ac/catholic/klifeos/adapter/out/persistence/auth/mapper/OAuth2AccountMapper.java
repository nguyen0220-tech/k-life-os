package kr.ac.catholic.klifeos.adapter.out.persistence.auth.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.OAuth2AccountJpaEntity;
import kr.ac.catholic.klifeos.core.domain.OAuth2Account;
import kr.ac.catholic.klifeos.core.domain.User;

public class OAuth2AccountMapper {
    public static OAuth2AccountJpaEntity toEntity(OAuth2Account domain) {
        OAuth2AccountJpaEntity entity = new OAuth2AccountJpaEntity();
        entity.setId(domain.getId());
        entity.setUser(UserJpaMapper.toEntity(domain.getUser()));
        entity.setProvider(domain.getProvider());
        entity.setProviderId(domain.getProviderId());
        entity.setEmailAddress(domain.getEmailAddress());
        entity.setCreatedAt(domain.getCreatedAt());

        return entity;
    }

    public static OAuth2Account toDomain(OAuth2AccountJpaEntity entity) {
        OAuth2Account domain = new OAuth2Account();
        domain.setId(entity.getId());
        domain.setUser(UserJpaMapper.toDomain(entity.getUser()));
        domain.setProvider(entity.getProvider());
        domain.setProviderId(entity.getProviderId());
        domain.setEmailAddress(entity.getEmailAddress());
        domain.setCreatedAt(entity.getCreatedAt());

        return domain;
    }

    public static OAuth2Account toDomainNonUser(OAuth2AccountJpaEntity entity) {
        OAuth2Account domain = new OAuth2Account();
        domain.setId(entity.getId());
        User userProxy = new User();
        userProxy.setId(entity.getUser().getId());
        domain.setUser(userProxy);
        domain.setProvider(entity.getProvider());
        domain.setProviderId(entity.getProviderId());
        domain.setEmailAddress(entity.getEmailAddress());
        domain.setCreatedAt(entity.getCreatedAt());

        return domain;
    }
}
