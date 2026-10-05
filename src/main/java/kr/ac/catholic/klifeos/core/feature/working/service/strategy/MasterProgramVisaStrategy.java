package kr.ac.catholic.klifeos.core.feature.working.service.strategy;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;

//대학원
public class MasterProgramVisaStrategy extends AbstractCalculateWorkingTime
        implements CalculateAllowedWorkingTimeHandler {

    private static final int TOPIK_CONDITION_4 = 4;
    private static final int CER_UNI_MAX_MINUTES = 2100; // 35*60
    private static final int NON_CER_UNI_MAX_MINUTES = 1800;
    private static final int PENALTY_MINUTES = 900;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.MASTER;
    }

    @Override
    public long calculateWorkingTimesForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION_4 ? CER_UNI_MAX_MINUTES : PENALTY_MINUTES;
    }

    @Override
    public long calculateWorkingTimesForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION_4 ? NON_CER_UNI_MAX_MINUTES : PENALTY_MINUTES;
    }
}
