package kr.ac.catholic.klifeos.adapter.in.web.manager.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AdminDashboard {
    private SignupSummary signupsSummary;
    private long oauth2Signups;
    private List<DailySignups> dailySignups;
    private List<VisaDistribution> visaDistribution;
}
