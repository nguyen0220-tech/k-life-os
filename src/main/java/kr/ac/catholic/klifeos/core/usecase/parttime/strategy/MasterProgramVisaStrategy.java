package kr.ac.catholic.klifeos.core.usecase.parttime.strategy;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

//대학원
public class MasterProgramVisaStrategy extends AbstractCalculateWorkingHours
        implements CalculateAllowedWorkingHoursHandler {

    private static final int TOPIK_CONDITION_4 = 4;
    private static final int CER_UNI_MAX_HOURS = 35;
    private static final int NON_CER_UNI_MAX_HOURS = 30;
    private static final int PENALTY_HOURS = 15;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.MASTER;
    }

    @Override
    public int calculateAllowedHours(CalculateWorkingHoursCommand command) {

        return super.calculate(command);
    }

    @Override
    public int calculateWorkingHoursForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION_4 ? CER_UNI_MAX_HOURS : PENALTY_HOURS;
    }

    @Override
    public int calculateWorkingHoursForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION_4 ? NON_CER_UNI_MAX_HOURS : PENALTY_HOURS;
    }
}
