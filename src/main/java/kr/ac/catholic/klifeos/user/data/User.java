package kr.ac.catholic.klifeos.user.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import kr.ac.catholic.klifeos.user.constant.TopikLevel;
import kr.ac.catholic.klifeos.user.constant.UserRole;
import kr.ac.catholic.klifeos.user.constant.Visa;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "users",
        indexes = {
                @Index(columnList = "email"),
                @Index(columnList = "username")
        },
        uniqueConstraints = {
                @UniqueConstraint(name = "uni_username", columnNames = {"username"}),
                @UniqueConstraint(name = "uni_email", columnNames = {"email"}),
                @UniqueConstraint(name = "uni_phone", columnNames = {"phone"})
        }
)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Visa visa;

    @Column(nullable = false)
    private LocalDate visaExpire;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TopikLevel topikLevel;

    @DecimalMin(value = "0.0")
    @DecimalMax(value = "4.5")
    private Float gpa;

    @Column(nullable = false)
    private boolean isBlocked;

    @Column(nullable = false)
    private boolean enabled;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void create() {
        this.isBlocked = false;
        this.enabled = false;
        this.createdAt = LocalDateTime.now();
    }

    public void setUserInfo(String username, String password, String email, String phone, String firstName, String lastName,
                            UserRole role, Visa visa, LocalDate visaExpire, TopikLevel topikLevel, Float gpa) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = role;
        this.visa = visa;
        this.visaExpire = visaExpire;
        this.topikLevel = topikLevel;
        this.gpa = gpa;
    }
}
