package kr.ac.catholic.klifeos.user.dto;

import jakarta.persistence.*;
import kr.ac.catholic.klifeos.user.constant.TopikLevel;
import kr.ac.catholic.klifeos.user.constant.UserRole;
import kr.ac.catholic.klifeos.user.constant.Visa;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class UserDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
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
}
