package kr.ac.catholic.klifeos.adapter.in.web.mapperweb;

import kr.ac.catholic.klifeos.adapter.in.dto.ProfileDashboard;
import kr.ac.catholic.klifeos.adapter.in.dto.UserDTO;
import kr.ac.catholic.klifeos.core.result.ProfileResult;
import kr.ac.catholic.klifeos.core.result.UserResult;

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

    public static ProfileDashboard toProfileDashboard(ProfileResult result) {
        return new ProfileDashboard(
                result.id(),
                result.firstNam() + " " + result.lastName(),
                result.visa(),
                result.visaExpire(),
                result.topikLevel(),
                result.topikExpire(),
                result.gpa(),
                result.academicYear(),
                result.certifiedUniversity()
        );
    }
}
