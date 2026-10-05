package kr.ac.catholic.klifeos.adapter.out.persistence.auth.data;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.UserRole;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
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
public class UserJpaEntity {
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

    private LocalDate topikExpire;

    @DecimalMin(value = "0.0")
    @DecimalMax(value = "4.5")
    private Float gpa;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AcademicYear academicYear;

    @Column(nullable = false)
    private Boolean certifiedUniversity;

    @Column(nullable = false)
    private Boolean isBlocked;

    @Column(nullable = false)
    private Boolean enabled;

    @Column(nullable = false)
    private LocalDateTime createdAt;

}
