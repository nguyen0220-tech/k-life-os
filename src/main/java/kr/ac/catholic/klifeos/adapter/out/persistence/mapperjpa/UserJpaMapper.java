package kr.ac.catholic.klifeos.adapter.out.persistence.mapperjpa;


import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserJpaEntity;
import kr.ac.catholic.klifeos.core.domain.User;

@SuppressWarnings("DuplicatedCode")
public class UserJpaMapper {

    public static UserJpaEntity toEntity(User domain) {
        UserJpaEntity entity = new UserJpaEntity();

        entity.setId(domain.getId());
        entity.setUsername(domain.getUsername());
        entity.setPassword(domain.getPassword());
        entity.setEmail(domain.getEmail());
        entity.setPhone(domain.getPhone());
        entity.setFirstName(domain.getFirstName());
        entity.setLastName(domain.getLastName());
        entity.setRole(domain.getRole());
        entity.setVisa(domain.getVisa());
        entity.setVisaExpire(domain.getVisaExpire());
        entity.setTopikLevel(domain.getTopikLevel());
        entity.setTopikExpire(domain.getTopikExpire());
        entity.setGpa(domain.getGpa());
        entity.setIsBlocked(domain.getIsBlocked());
        entity.setEnabled(domain.getEnabled());
        entity.setCreatedAt(domain.getCreatedAt());

        return entity;
    }

    public static User toDomain(UserJpaEntity entity) {
        User user = new User();

        user.setId(entity.getId());
        user.setUsername(entity.getUsername());
        user.setPassword(entity.getPassword());
        user.setEmail(entity.getEmail());
        user.setPhone(entity.getPhone());
        user.setFirstName(entity.getFirstName());
        user.setLastName(entity.getLastName());
        user.setRole(entity.getRole());
        user.setVisa(entity.getVisa());
        user.setVisaExpire(entity.getVisaExpire());
        user.setTopikLevel(entity.getTopikLevel());
        user.setTopikExpire(entity.getTopikExpire());
        user.setGpa(entity.getGpa());
        user.setIsBlocked(entity.getIsBlocked());
        user.setEnabled(entity.getEnabled());
        user.setCreatedAt(entity.getCreatedAt());

        return user;
    }

    public static User toDomainProxy(UserJpaEntity entity) {
        User user = new User();
        user.setId(entity.getId());

        return user;
    }

}