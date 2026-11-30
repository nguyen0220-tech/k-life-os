package kr.ac.catholic.klifeos.adapter.out.persistence.auth.data;

import jakarta.persistence.*;
import kr.ac.catholic.klifeos.core.domain.constant.OAuth2Provider;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

@Table(name = "oauth2_accounts")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OAuth2AccountJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private UserJpaEntity user;

    @Enumerated(EnumType.STRING)
    private OAuth2Provider provider;

    @Column(nullable = false)
    private String providerId;

    @Column(nullable = false)
    private String emailAddress;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
