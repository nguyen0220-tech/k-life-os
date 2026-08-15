package kr.ac.catholic.klifeos.adapter.in.dto;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import kr.ac.catholic.klifeos.core.result.ProfileResult;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class UserDashboard {
    private final Long id;
    private final String fullName;
    private final Visa visa;
    private final LocalDate visaExpire;
    private final TopikLevel topikLevel;
    private final LocalDate topikExpire;
    private final Float gpa;
    private final AcademicYear academicYear;
    private final Boolean certifiedUniversity;

    public UserDashboard(ProfileResult result) {
        this.id = result.id();
        this.fullName = result.firstNam() + " " + result.lastName();
        this.visa = result.visa();
        this.visaExpire = result.visaExpire();
        this.topikLevel = result.topikLevel();
        this.topikExpire = result.topikExpire();
        this.gpa = result.gpa();
        this.academicYear = result.academicYear();
        this.certifiedUniversity = result.certifiedUniversity();
    }
}
