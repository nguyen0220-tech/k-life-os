package kr.ac.catholic.klifeos.core.usecase.mapperdomain;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.usecase.result.ProfileResult;
import kr.ac.catholic.klifeos.core.usecase.result.UserResult;

public class UserDomainMapper {
    public static UserResult toUserResult(User domain) {

        return new UserResult(
                domain.getId(),
                domain.getUsername(),
                domain.getEmail(),
                domain.getPhone(),
                domain.getFirstName(),
                domain.getLastName(),
                domain.getRole(),
                domain.getVisa(),
                domain.getVisaExpire(),
                domain.getTopikLevel(),
                domain.getTopikExpire(),
                domain.getGpa(),
                domain.isBlocked(),
                domain.isEnabled(),
                domain.getCreatedAt()
        );
    }

    public static ProfileResult toProfileResult(User domain) {
        return new ProfileResult(
                domain.getId(),
                domain.getFirstName(),
                domain.getLastName(),
                domain.getVisa(),
                domain.getVisaExpire(),
                domain.getTopikLevel(),
                domain.getTopikExpire(),
                domain.getGpa()
        );
    }
}
