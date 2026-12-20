package kr.ac.catholic.klifeos.core.feature.analysis.service.wokrtime;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.feature.analysis.port.in.command.CalculateWorkingHoursCommand;

public abstract class AbstractCalculateWorkingTime implements CalculateAllowedWorkingTimeHandler {

    @Override
    public final Long calculateAllowedTimes(CalculateWorkingHoursCommand command) {
        if (command.getCertifiedUniversity() == Boolean.TRUE) {
            return calculateWorkingTimesForCertifiedUniversity(
                    command.getTopikLevel(), command.getAcademicYear());
        } else if (command.getCertifiedUniversity() == Boolean.FALSE) {
            return calculateWorkingTimesForNonCertifiedUniversity(
                    command.getTopikLevel(), command.getAcademicYear()
            );
        } else return null;
    }

    public abstract Long calculateWorkingTimesForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear);

    public abstract Long calculateWorkingTimesForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear);
}
