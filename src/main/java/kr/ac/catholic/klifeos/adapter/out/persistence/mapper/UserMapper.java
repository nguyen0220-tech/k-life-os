package kr.ac.catholic.klifeos.adapter.out.persistence.mapper;


import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserJpaEntity;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.adapter.in.dto.UserDTO;

@SuppressWarnings("DuplicatedCode")
public class UserMapper {

    public static UserDTO toDTO(User user) {
        UserDTO userDTO = new UserDTO();

        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setEmail(user.getEmail());
        userDTO.setPhone(user.getPhone());
        userDTO.setFirstName(user.getFirstName());
        userDTO.setLastName(user.getLastName());
        userDTO.setRole(user.getRole());
        userDTO.setVisa(user.getVisa());
        userDTO.setVisaExpire(user.getVisaExpire());
        userDTO.setTopikLevel(user.getTopikLevel());
        userDTO.setTopikExpire(user.getTopikExpire());
        userDTO.setGpa(user.getGpa());
        userDTO.setBlocked(user.isBlocked());
        userDTO.setEnabled(user.isEnabled());
        userDTO.setCreatedAt(user.getCreatedAt());

        return userDTO;
    }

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
        entity.setBlocked(domain.isBlocked());
        entity.setEnabled(domain.isEnabled());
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
        user.setBlocked(entity.isBlocked());
        user.setEnabled(entity.isEnabled());
        user.setCreatedAt(entity.getCreatedAt());

        return user;
    }

    public static User toDomainProxy(UserJpaEntity entity) {
        User user = new User();
        user.setId(entity.getId());

        return user;
    }

}