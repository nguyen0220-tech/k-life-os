package kr.ac.catholic.klifeos.adapter.in.web.dashboard.mapeer;

import kr.ac.catholic.klifeos.adapter.in.web.dashboard.dto.TodayCourseDTO;
import kr.ac.catholic.klifeos.adapter.in.web.dashboard.dto.UserDashboard;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.ProfileResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TodayCourseResult;

public class UserDashboardMapper {
    public static UserDashboard toDashboard(ProfileResult profileResult) {
        UserDashboard dashboard = new UserDashboard();
        dashboard.setId(profileResult.id());
        dashboard.setVisa(profileResult.visa());
        dashboard.setVisaExpire(profileResult.visaExpire());
        dashboard.setTopikLevel(profileResult.topikLevel());
        dashboard.setTopikExpire(profileResult.topikExpire());
        dashboard.setGpa(profileResult.gpa());
        dashboard.setAcademicYear(profileResult.academicYear());
        dashboard.setCertifiedUniversity(profileResult.certifiedUniversity());

        return dashboard;
    }

    public static TodayCourseDTO todayCourseDTO(TodayCourseResult result) {
        return new TodayCourseDTO(
                result.id(),
                result.courseName(),
                result.credits(),
                result.type()
        );
    }
}
