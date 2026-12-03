package kr.ac.catholic.klifeos.adapter.out.persistence.manager.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.projection.DailyCountProjection;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.projection.SignupSummaryProjection;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.projection.VisaDistributionProjection;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.DailySignupsResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.SignupSummaryResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.VisaDistributionResult;

public class AdminDashboardMapper {
    public static SignupSummaryResult toSignupsSummaryResult(SignupSummaryProjection projection) {
        return new SignupSummaryResult(
                projection.getTotalUsers(),
                projection.getTodaySignups(),
                projection.getPendingEmailVerificationCount()
        );
    }

    public static DailySignupsResult toDailySignupsResult(DailyCountProjection projection) {
        return new DailySignupsResult(
                projection.getDate(),
                projection.getCount()
        );
    }

    public static VisaDistributionResult toVisaDistributionResult(VisaDistributionProjection projection) {
        return new VisaDistributionResult(
                projection.getVisa(),
                projection.getCount()
        );
    }
}
