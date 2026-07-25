package kr.ac.catholic.klifeos.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "user_avatar",
        indexes = @Index(columnList = "user_id")
)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserAvatarJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserJpaEntity user;

    @Column(nullable = false)
    private String avatarUrl;

    @Column(nullable = false)
    private String publicId;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
