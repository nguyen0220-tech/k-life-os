package kr.ac.catholic.klifeos.adapter.in.web.analysis.dto;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserDashboard {
    private Long id;
    private Visa visa;
    private LocalDate visaExpire;
    private Long visaRemainingDays;
    private TopikLevel topikLevel;
    private LocalDate topikExpire;
    private Long topikRemainingDays;
    private Float gpa;
    private AcademicYear academicYear;
    private Boolean certifiedUniversity;
}
