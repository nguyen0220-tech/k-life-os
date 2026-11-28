package kr.ac.catholic.klifeos.core.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RefreshToken {
    private static final int PLUS_DAY = 3;

    private String token;
    private User user;
    private String deviceId;
    private LocalDateTime expiryDate;
    private boolean revoked;
    private LocalDateTime createAt;

    public static RefreshToken create(String token, User user, String deviceId, LocalDateTime now) {
        return new RefreshToken(
                token,
                user,
                deviceId,
                now.plusDays(PLUS_DAY),
                false,
                now
        );
    }

    public boolean isValid(LocalDateTime now) {
        return !this.isRevoked() && this.getExpiryDate().isAfter(now);
    }
}
