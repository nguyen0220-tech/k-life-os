package kr.ac.catholic.klifeos.core.feature.working.port.in.command;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class CalculateWorkingHoursCommand {
    private Long userId;
    private Visa visa;
    private TopikLevel topikLevel;
    private AcademicYear academicYear;
    private Boolean certifiedUniversity;
}
