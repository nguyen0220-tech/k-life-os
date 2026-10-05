package kr.ac.catholic.klifeos.adapter.in.web.manager.dto;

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
public class UserDTO {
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
    private LocalDate topikExpire;
    private Float gpa;
    private boolean blocked;
    private boolean enabled;
    private LocalDateTime createdAt;
}