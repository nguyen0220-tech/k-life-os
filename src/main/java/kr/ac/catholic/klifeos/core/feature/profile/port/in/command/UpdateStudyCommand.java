package kr.ac.catholic.klifeos.core.feature.profile.port.in.command;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
@Setter
public class UpdateStudyCommand {
    private TopikLevel topikLeve;
    private LocalDate topikExpire;
    private Float gpa;
    private AcademicYear academicYear;
    private Boolean certifiedUniversity;
}
