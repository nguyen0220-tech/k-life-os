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
    private String token;
    private User user;
    private String deviceId;
    private LocalDateTime expiryDate;
    private boolean revoked;
    private LocalDateTime createAt;

    public static RefreshToken create(String token, User user, String deviceId) {
        return new RefreshToken(
                token,
                user,
                deviceId,
                LocalDateTime.now().plusDays(3),
                false,
                LocalDateTime.now()
        );
    }

    public boolean isValid() {
        return !this.isRevoked() && this.getExpiryDate().isAfter(LocalDateTime.now());
    }
}
