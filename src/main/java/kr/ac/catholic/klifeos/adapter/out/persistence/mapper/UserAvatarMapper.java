package kr.ac.catholic.klifeos.adapter.out.persistence.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserAvatarJpaEntity;
import kr.ac.catholic.klifeos.core.domain.UserAvatar;

public class UserAvatarMapper {
    public static UserAvatar toDomain(UserAvatarJpaEntity entity) {
        UserAvatar domain = new UserAvatar();

        domain.setId(entity.getId());
        domain.setUser(UserMapper.toDomainProxy(entity.getUser()));
        domain.setAvatarUrl(entity.getAvatarUrl());
        domain.setPublicId(entity.getPublicId());
        domain.setCreatedAt(entity.getCreatedAt());

        return domain;
    }

    public static UserAvatarJpaEntity toEntity(UserAvatar domain) {
        UserAvatarJpaEntity entity = new UserAvatarJpaEntity();

        entity.setId(domain.getId());
        entity.setAvatarUrl(domain.getAvatarUrl());
        entity.setPublicId(domain.getPublicId());
        entity.setCreatedAt(domain.getCreatedAt());

        return entity;
    }
}
