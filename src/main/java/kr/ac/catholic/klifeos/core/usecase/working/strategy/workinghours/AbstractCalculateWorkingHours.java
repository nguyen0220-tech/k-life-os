package kr.ac.catholic.klifeos.core.usecase.working.strategy.workinghours;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;

public abstract class AbstractCalculateWorkingHours implements CalculateAllowedWorkingHoursHandler {

    @Override
    public final int calculateAllowedHours(CalculateWorkingHoursCommand command) {
        if (command.getCertifiedUniversity()) {
            return calculateWorkingHoursForCertifiedUniversity(
                    command.getTopikLevel(), command.getAcademicYear());
        } else {
            return calculateWorkingHoursForNonCertifiedUniversity(
                    command.getTopikLevel(), command.getAcademicYear()
            );
        }
    }

    public abstract int calculateWorkingHoursForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear);

    public abstract int calculateWorkingHoursForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear);
}
