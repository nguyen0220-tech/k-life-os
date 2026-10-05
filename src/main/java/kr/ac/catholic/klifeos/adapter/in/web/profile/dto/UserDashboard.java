package kr.ac.catholic.klifeos.adapter.in.web.profile.dto;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.ProfileResult;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@NoArgsConstructor
@Getter
@Setter
public class UserDashboard {
    private Long id;
    private String firstName;
    private String lastName;
    private Visa visa;
    private LocalDate visaExpire;
    private TopikLevel topikLevel;
    private LocalDate topikExpire;
    private Float gpa;
    private AcademicYear academicYear;
    private Boolean certifiedUniversity;

    public UserDashboard(ProfileResult result) {
        this.id = result.id();
        this.firstName = result.firstNam();
        this.lastName = result.lastName();
        this.visa = result.visa();
        this.visaExpire = result.visaExpire();
        this.topikLevel = result.topikLevel();
        this.topikExpire = result.topikExpire();
        this.gpa = result.gpa();
        this.academicYear = result.academicYear();
        this.certifiedUniversity = result.certifiedUniversity();
    }
}
