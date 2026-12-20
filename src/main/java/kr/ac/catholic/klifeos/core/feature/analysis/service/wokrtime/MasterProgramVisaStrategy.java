package kr.ac.catholic.klifeos.core.feature.analysis.service.wokrtime;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;

//대학원
public class MasterProgramVisaStrategy extends AbstractCalculateWorkingTime
        implements CalculateAllowedWorkingTimeHandler {

    private static final int TOPIK_CONDITION_4 = 4;
    private static final Long CER_UNI_MAX_MINUTES = 2100L; // 35*60
    private static final Long NON_CER_UNI_MAX_MINUTES = 1800L;
    private static final Long PENALTY_MINUTES = 900L;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.MASTER;
    }

    @Override
    public Long calculateWorkingTimesForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION_4 ? CER_UNI_MAX_MINUTES : PENALTY_MINUTES;
    }

    @Override
    public Long calculateWorkingTimesForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION_4 ? NON_CER_UNI_MAX_MINUTES : PENALTY_MINUTES;
    }
}
