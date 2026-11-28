package kr.ac.catholic.klifeos.core.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AccountVerification {
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final Duration VALID_DURATION = Duration.ofDays(3);

    private Long id;
    private User user;
    private String code;
    private LocalDateTime expiryDate;
    private int failedAttempts;
    private LocalDateTime created;

    public void issue(LocalDateTime now) {
        this.code = generateOtp();
        this.created = now;
        this.expiryDate = now.plus(VALID_DURATION);
    }

    public static String generateOtp() {
        int otp = 100000 + RANDOM.nextInt(900000);
        return String.valueOf(otp);
    }
}
