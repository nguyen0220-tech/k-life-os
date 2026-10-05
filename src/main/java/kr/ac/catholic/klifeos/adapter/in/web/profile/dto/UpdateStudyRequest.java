package kr.ac.catholic.klifeos.adapter.in.web.profile.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class UpdateStudyRequest {
    private TopikLevel topikLevel;
    private LocalDate topikExpire;

    @DecimalMin(value = "0.0", message = "다시 확인하세요")
    @DecimalMax(value = "4.5", message = "다시 확인하세요")
    private Float gpa;

    private AcademicYear academicYear;
    private Boolean certifiedUniversity;
}
