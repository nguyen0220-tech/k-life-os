package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.UserRole;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String firstName;
    private String lastName;
    private UserRole role;
    private Visa visa;
    private LocalDate visaExpire;
    private TopikLevel topikLevel;
    private Float gpa;
    private boolean isBlocked;
    private boolean enabled;
    private LocalDateTime createdAt;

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
