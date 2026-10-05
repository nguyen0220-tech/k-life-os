package kr.ac.catholic.klifeos.core.feature.working.service.strategy;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;

//전문대
public class AssociateProgramVisaStrategy extends AbstractCalculateWorkingTime
        implements CalculateAllowedWorkingTimeHandler {

    private static final int TOPIK_CONDITION = 3;
    private static final int CER_UNI_MAX_MINUTES = 1800; //30*60
    private static final int NON_CER_UNI_MAX_MINUTES = 1500; // 25*60
    private static final int PENALTY_MINUTES = 600; //10*60

    @Override
    public ProgramType getProgramType() {
        return ProgramType.ASSOCIATE;
    }

    @Override
    public long calculateWorkingTimesForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION ? CER_UNI_MAX_MINUTES : PENALTY_MINUTES;
    }

    @Override
    public long calculateWorkingTimesForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION ? NON_CER_UNI_MAX_MINUTES : PENALTY_MINUTES;
    }
}
