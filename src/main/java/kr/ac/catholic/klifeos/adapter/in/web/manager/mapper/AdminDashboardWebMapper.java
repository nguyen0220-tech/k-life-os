package kr.ac.catholic.klifeos.adapter.in.web.manager.mapper;

import kr.ac.catholic.klifeos.adapter.in.web.manager.dto.AdminDashboard;
import kr.ac.catholic.klifeos.adapter.in.web.manager.dto.DailySignups;
import kr.ac.catholic.klifeos.adapter.in.web.manager.dto.SignupSummary;
import kr.ac.catholic.klifeos.adapter.in.web.manager.dto.VisaDistribution;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.AdminDashboardResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.DailySignupsResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.SignupSummaryResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.VisaDistributionResult;

public class AdminDashboardWebMapper {
    public static AdminDashboard toAdminDashboard(AdminDashboardResult result) {
        return new AdminDashboard(
                toSignupSummary(result.getSignupSummaryResult()),
                result.getOauth2Signups(),
                result.getDailySignupsResults().stream()
                        .map(AdminDashboardWebMapper::toDailySignups)
                        .toList(),
                result.getVisaDistributionResults().stream()
                        .map(AdminDashboardWebMapper::toVisaDistribution)
                        .toList()
        );
    }

    private static SignupSummary toSignupSummary(SignupSummaryResult result) {
        return new SignupSummary(
                result.getTotalUsers(),
                result.getTodaySignups(),
                result.getPendingEmailVerificationCount()
        );
    }


    private static DailySignups toDailySignups(DailySignupsResult result) {
        return new DailySignups(
                result.getDate(),
                result.getCount()
        );
    }

    private static VisaDistribution toVisaDistribution(VisaDistributionResult result) {
        return new VisaDistribution(
                result.getVisa(),
                result.getCount(),
                result.getRate()
        );
    }
}
