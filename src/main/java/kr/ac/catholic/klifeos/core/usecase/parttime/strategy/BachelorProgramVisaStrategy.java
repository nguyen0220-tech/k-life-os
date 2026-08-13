package kr.ac.catholic.klifeos.core.usecase.parttime.strategy;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

//대학교
public class BachelorProgramVisaStrategy extends AbstractCalculateWorkingHours
        implements CalculateAllowedWorkingHoursHandler {

    private static final int TOPIK_CONDITION_3 = 3;
    private static final int TOPIK_CONDITION_4 = 4;
    private static final int CER_UNI_MAX_HOURS = 30;
    private static final int NON_CER_UNI_MAX_HOURS = 25;
    private static final int PENALTY_HOURS = 10;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.BACHELOR;
    }

    @Override
    public int calculateAllowedHours(CalculateWorkingHoursCommand command) {

        return super.calculate(command);
    }

    @Override
    public int calculateWorkingHoursForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return calculateByAcademicYear(topikLevel, academicYear, CER_UNI_MAX_HOURS);
    }

    @Override
    public int calculateWorkingHoursForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return calculateByAcademicYear(topikLevel, academicYear, NON_CER_UNI_MAX_HOURS);
    }

    private int calculateByAcademicYear(TopikLevel topikLevel, AcademicYear academicYear, int nonCerUniMaxHours) {
        if (academicYear == AcademicYear.FIRST_YEAR || academicYear == AcademicYear.SECOND_YEAR) {
            return topikLevel.getValue() >= TOPIK_CONDITION_3 ? nonCerUniMaxHours : PENALTY_HOURS;
        } else if (academicYear == AcademicYear.THIRD_YEAR || academicYear == AcademicYear.FOURTH_YEAR) {
            return topikLevel.getValue() >= TOPIK_CONDITION_4 ? nonCerUniMaxHours : PENALTY_HOURS;
        }
        return 0;
    }
}
