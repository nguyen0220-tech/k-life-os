package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.UserRole;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import kr.ac.catholic.klifeos.core.usecase.port.in.auth.RegistryCommand;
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

    public void setNewUserInfo(RegistryCommand command) {
        this.username = command.getUsername();
        this.email = command.getEmail();
        this.phone = command.getPhone();
        this.firstName = command.getFirstName();
        this.lastName = command.getLastName();
        this.role = UserRole.USER;
        this.visa = command.getVisa();
        this.visaExpire = command.getVisaExpire();
        this.topikLevel = command.getTopikLevel();
        this.gpa = command.getGpa();
        this.isBlocked = false;
        this.enabled = false;
        this.createdAt = LocalDateTime.now();
    }
}
