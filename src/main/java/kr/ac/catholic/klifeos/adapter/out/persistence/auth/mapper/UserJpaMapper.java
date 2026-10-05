package kr.ac.catholic.klifeos.adapter.out.persistence.auth.mapper;


import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.UserJpaEntity;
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
        entity.setAcademicYear(domain.getAcademicYear());
        entity.setCertifiedUniversity(domain.getCertifiedUniversity());
        entity.setIsBlocked(domain.getIsBlocked());
        entity.setEnabled(domain.getEnabled());
        entity.setCreatedAt(domain.getCreatedAt());

        return entity;
    }

    public static User toDomain(UserJpaEntity entity) {
        User domain = new User();

        domain.setId(entity.getId());
        domain.setUsername(entity.getUsername());
        domain.setPassword(entity.getPassword());
        domain.setEmail(entity.getEmail());
        domain.setPhone(entity.getPhone());
        domain.setFirstName(entity.getFirstName());
        domain.setLastName(entity.getLastName());
        domain.setRole(entity.getRole());
        domain.setVisa(entity.getVisa());
        domain.setVisaExpire(entity.getVisaExpire());
        domain.setTopikLevel(entity.getTopikLevel());
        domain.setTopikExpire(entity.getTopikExpire());
        domain.setGpa(entity.getGpa());
        domain.setAcademicYear(entity.getAcademicYear());
        domain.setCertifiedUniversity(entity.getCertifiedUniversity());
        domain.setIsBlocked(entity.getIsBlocked());
        domain.setEnabled(entity.getEnabled());
        domain.setCreatedAt(entity.getCreatedAt());

        return domain;
    }

    public static User toDomainProxy(UserJpaEntity entity) {
        User user = new User();
        user.setId(entity.getId());

        return user;
    }

}