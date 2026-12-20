package kr.ac.catholic.klifeos.core.feature.analysis.service.wokrtime;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;

//전문대
public class AssociateProgramVisaStrategy extends AbstractCalculateWorkingTime
        implements CalculateAllowedWorkingTimeHandler {

    private static final int TOPIK_CONDITION = 3;
    private static final Long CER_UNI_MAX_MINUTES = 1800L; //30*60
    private static final Long NON_CER_UNI_MAX_MINUTES = 1500L; // 25*60
    private static final Long PENALTY_MINUTES = 600L; //10*60

    @Override
    public ProgramType getProgramType() {
        return ProgramType.ASSOCIATE;
    }

    @Override
    public Long calculateWorkingTimesForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION ? CER_UNI_MAX_MINUTES : PENALTY_MINUTES;
    }

    @Override
    public Long calculateWorkingTimesForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return topikLevel.getValue() >= TOPIK_CONDITION ? NON_CER_UNI_MAX_MINUTES : PENALTY_MINUTES;
    }
}
