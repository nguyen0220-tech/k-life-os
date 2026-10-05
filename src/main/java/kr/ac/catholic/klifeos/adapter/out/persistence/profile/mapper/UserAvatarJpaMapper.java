package kr.ac.catholic.klifeos.adapter.out.persistence.profile.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.mapper.UserJpaMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.profile.data.UserAvatarJpaEntity;
import kr.ac.catholic.klifeos.core.domain.UserAvatar;

public class UserAvatarJpaMapper {
    public static UserAvatar toDomain(UserAvatarJpaEntity entity) {
        UserAvatar domain = new UserAvatar();

        domain.setId(entity.getId());
        domain.setUser(UserJpaMapper.toDomainProxy(entity.getUser()));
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
