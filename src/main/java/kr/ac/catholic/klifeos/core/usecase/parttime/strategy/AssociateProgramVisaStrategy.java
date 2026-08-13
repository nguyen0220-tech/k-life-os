package kr.ac.catholic.klifeos.core.usecase.parttime.strategy;

import kr.ac.catholic.klifeos.core.command.CalculateWorkingHoursCommand;
import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.enums.ProgramType;

//전문대
public class AssociateProgramVisaStrategy extends AbstractCalculateWorkingHours
        implements CalculateAllowedWorkingHoursHandler {

    private static final int TOPIK_CONDITION = 3;
    private static final int CER_UNI_MAX_HOURS = 30;
    private static final int NON_CER_UNI_MAX_HOURS = 25;
    private static final int PENALTY_HOURS = 10;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.ASSOCIATE;
    }

    @Override
    public int calculateAllowedHours(CalculateWorkingHoursCommand command) {

        return super.calculate(command);
    }

    @Override
    public int calculateWorkingHoursForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION ? CER_UNI_MAX_HOURS : PENALTY_HOURS;
    }

    @Override
    public int calculateWorkingHoursForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION ? NON_CER_UNI_MAX_HOURS : PENALTY_HOURS;
    }
}
