package kr.ac.catholic.klifeos.core.feature.profile.mapper;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.ProfileResult;

public class ProfileMapper {
    public static ProfileResult toProfileResult(User domain) {
        return new ProfileResult(
                domain.getId(),
                domain.getFirstName(),
                domain.getLastName(),
                domain.getVisa(),
                domain.getVisaExpire(),
                domain.getTopikLevel(),
                domain.getTopikExpire(),
                domain.getGpa(),
                domain.getAcademicYear(),
                domain.getCertifiedUniversity()
        );
    }
}
