package kr.ac.catholic.klifeos.core.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AccountVerifyToken {
    private Long id;
    private User user;
    private String verifyToken;
    private LocalDateTime expiryDate;
    private int retry;
    private LocalDateTime created;

    public void reissueVerifyToken() {
        this.verifyToken = UUID.randomUUID().toString();
        this.expiryDate = LocalDateTime.now().plusDays(3);
        this.created = LocalDateTime.now();
    }
}
