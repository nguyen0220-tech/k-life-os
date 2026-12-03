package kr.ac.catholic.klifeos.core.feature.manager.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AdminDashboardResult {
    private SignupSummaryResult signupSummaryResult;
    private long oauth2Signups;
    private List<DailySignupsResult> dailySignupsResults;
    private List<VisaDistributionResult> visaDistributionResults;
}