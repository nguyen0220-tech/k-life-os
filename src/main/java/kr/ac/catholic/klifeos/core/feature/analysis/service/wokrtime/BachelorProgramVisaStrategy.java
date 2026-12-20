package kr.ac.catholic.klifeos.core.feature.analysis.service.wokrtime;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.ProgramType;

//대학교
public class BachelorProgramVisaStrategy extends AbstractCalculateWorkingTime
        implements CalculateAllowedWorkingTimeHandler {

    private static final int TOPIK_CONDITION_3 = 3;
    private static final int TOPIK_CONDITION_4 = 4;
    private static final int CER_UNI_MAX_MINUTES = 1800;
    private static final int NON_CER_UNI_MAX_MINUTES = 1500;
    private static final int PENALTY_MINUTES = 600;

    @Override
    public ProgramType getProgramType() {
        return ProgramType.BACHELOR;
    }

    @Override
    public Long calculateWorkingTimesForCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return calculateByAcademicYear(topikLevel, academicYear, CER_UNI_MAX_MINUTES);
    }

    @Override
    public Long calculateWorkingTimesForNonCertifiedUniversity(TopikLevel topikLevel, AcademicYear academicYear) {
        return calculateByAcademicYear(topikLevel, academicYear, NON_CER_UNI_MAX_MINUTES);
    }

    private Long calculateByAcademicYear(TopikLevel topikLevel, AcademicYear academicYear, long maxHours) {
        if (academicYear == AcademicYear.FIRST_YEAR || academicYear == AcademicYear.SECOND_YEAR) {
            return topikLevel.getValue() >= TOPIK_CONDITION_3 ? maxHours : PENALTY_MINUTES;
        } else if (academicYear == AcademicYear.THIRD_YEAR || academicYear == AcademicYear.FOURTH_YEAR) {
            return topikLevel.getValue() >= TOPIK_CONDITION_4 ? maxHours : PENALTY_MINUTES;
        } else
            return null;
    }
}
