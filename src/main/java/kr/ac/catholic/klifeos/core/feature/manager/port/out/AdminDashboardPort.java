package kr.ac.catholic.klifeos.core.feature.manager.port.out;

import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.DailySignupsResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.SignupSummaryResult;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.VisaDistributionResult;

import java.time.LocalDateTime;
import java.util.List;

public interface AdminDashboardPort {
    SignupSummaryResult getSignupSummary(LocalDateTime from, LocalDateTime to, LocalDateTime todayStart);

    List<DailySignupsResult> getDailySignups(LocalDateTime from, LocalDateTime to);

    List<VisaDistributionResult> getVisaDistribution(LocalDateTime from, LocalDateTime to);

    long getOauth2SignupsByRange(LocalDateTime from, LocalDateTime to);
}
