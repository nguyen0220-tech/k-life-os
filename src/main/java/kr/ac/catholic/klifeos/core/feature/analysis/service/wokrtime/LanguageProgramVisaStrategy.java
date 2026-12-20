package kr.ac.catholic.klifeos.core.feature.analysis.service.wokrtime;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;

//어학당
public class LanguageProgramVisaStrategy extends AbstractCalculateWorkingTime
        implements CalculateAllowedWorkingTimeHandler {

    private static final int TOPIK_CONDITION = 2;
    private static final Long CER_UNI_MAX_MINUTES = 1500L;
    private static final Long NON_CER_UNI_MAX_MINUTES = 1200L;
    private static final Long PENALTY_MINUTES = 600L;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.LANGUAGE;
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
