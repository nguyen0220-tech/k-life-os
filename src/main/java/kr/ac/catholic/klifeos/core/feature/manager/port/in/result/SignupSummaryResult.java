package kr.ac.catholic.klifeos.core.feature.manager.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SignupSummaryResult {
    private long totalUsers;
    private long todaySignups;
    private long pendingEmailVerificationCount;

}
