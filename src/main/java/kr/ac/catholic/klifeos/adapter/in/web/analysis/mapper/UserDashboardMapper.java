package kr.ac.catholic.klifeos.adapter.in.web.analysis.mapper;

import kr.ac.catholic.klifeos.adapter.in.web.analysis.dto.UserDashboard;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.ProfileResult;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class UserDashboardMapper {
    public static UserDashboard toDashboard(ProfileResult profileResult) {
        UserDashboard dashboard = new UserDashboard();
        dashboard.setId(profileResult.id());
        dashboard.setVisa(profileResult.visa());
        LocalDate visaExpire = profileResult.visaExpire();
        dashboard.setVisaExpire(visaExpire);
        dashboard.setVisaRemainingDays(calculateVisaRemainingDays(visaExpire));
        dashboard.setTopikLevel(profileResult.topikLevel());
        LocalDate topikExpire = profileResult.topikExpire();
        dashboard.setTopikExpire(topikExpire);
        dashboard.setTopikRemainingDays(calculateTopikRemainingDays(topikExpire));
        dashboard.setGpa(profileResult.gpa());
        dashboard.setAcademicYear(profileResult.academicYear());
        dashboard.setCertifiedUniversity(profileResult.certifiedUniversity());

        return dashboard;
    }

    private static Long calculateVisaRemainingDays(LocalDate visaExpire) {
        return visaExpire == null ?
                null : Math.max(0, ChronoUnit.DAYS.between(LocalDate.now(), visaExpire));
    }

    private static Long calculateTopikRemainingDays(LocalDate topikExpire) {
        return topikExpire == null ?
                null : Math.max(0, ChronoUnit.DAYS.between(LocalDate.now(), topikExpire));
    }
}
