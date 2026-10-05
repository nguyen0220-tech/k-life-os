package kr.ac.catholic.klifeos.core.feature.auth.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FindUsernameResult {
    private String otp;
    private String email;
    private String username;
    private int failedAttempts;
    private LocalDateTime issuedAt;

    public void verifyFailure() {
        this.failedAttempts++;
    }
}