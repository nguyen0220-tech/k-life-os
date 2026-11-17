package kr.ac.catholic.klifeos.adapter.in.web.manager.mapper;

import kr.ac.catholic.klifeos.adapter.in.web.manager.dto.UserDTO;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.UserResult;

public class UserWebMapper {
    public static UserDTO userDTO(UserResult result) {
        return new UserDTO(
                result.id(),
                result.username(),
                result.email(),
                result.phone(),
                result.firstName(),
                result.lastName(),
                result.role(),
                result.visa(),
                result.visaExpire(),
                result.topikLevel(),
                result.topikExpire(),
                result.gpa(),
                result.isBlocked(),
                result.enabled(),
                result.createdAt()
        );
    }

}
