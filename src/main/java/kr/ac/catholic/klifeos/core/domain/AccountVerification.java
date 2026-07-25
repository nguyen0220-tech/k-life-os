package kr.ac.catholic.klifeos.core.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AccountVerification {
    private static final SecureRandom RANDOM = new SecureRandom();

    private Long id;
    private User user;
    private String code;
    private LocalDateTime expiryDate;
    private int failedAttempts;
    private LocalDateTime created;

    public void issue() {
        this.code = generateOtp();
        this.expiryDate = LocalDateTime.now().plusDays(3);
        this.created = LocalDateTime.now();
    }

    public static String generateOtp() {
        int otp = 100000 + RANDOM.nextInt(900000);
        return String.valueOf(otp);
    }
}
