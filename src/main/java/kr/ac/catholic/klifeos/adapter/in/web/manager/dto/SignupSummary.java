package kr.ac.catholic.klifeos.adapter.in.web.manager.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class SignupSummary {
    private long totalUsers;
    private long todaySignups;
    private long pendingEmailVerificationCount;
}
