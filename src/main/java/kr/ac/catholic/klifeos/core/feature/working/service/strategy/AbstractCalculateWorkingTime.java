package kr.ac.catholic.klifeos.core.feature.working.service.strategy;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;

public abstract class AbstractCalculateWorkingTime implements CalculateAllowedWorkingTimeHandler {

    @Override
    public final long calculateAllowedTimes(CalculateWorkingHoursCommand command) {
        if (command.getCertifiedUniversity()) {
            return calculateWorkingTimesForCertifiedUniversity(
                    command.getTopikLevel(), command.getAcademicYear());
        } else {
            return calculateWorkingTimesForNonCertifiedUniversity(
                    command.getTopikLevel(), command.getAcademicYear()
            );
        }
    }

    public abstract long calculateWorkingTimesForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear);

    public abstract long calculateWorkingTimesForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear);
}
