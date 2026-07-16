package kr.ac.catholic.klifeos.auth.data;

import jakarta.persistence.*;
import kr.ac.catholic.klifeos.user.data.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "account_verify_token",
        indexes = @Index(columnList = "verify_token")
)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AccountVerifyToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @Column(nullable = false, unique = true)
    private String verifyToken;

    @Column(nullable = false)
    private LocalDateTime expiryDate;

    @Column(nullable = false)
    private int retry;

    @Column(nullable = false)
    private LocalDateTime created;

    @PrePersist
    protected void create() {
        this.retry = 1;
    }
}
