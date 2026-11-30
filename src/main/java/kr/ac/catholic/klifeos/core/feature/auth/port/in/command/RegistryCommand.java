package kr.ac.catholic.klifeos.core.feature.auth.port.in.command;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RegistryCommand {
    private String username;
    private String password;
    private String email;
    private String phone;
    private String firstName;
    private String lastName;
    private Visa visa;
    private LocalDate visaExpire;
    private TopikLevel topikLevel;
    private LocalDate topikExpire;
    private Float gpa;
    private AcademicYear academicYear;
    private boolean certifiedUniversity;

    public RegistryCommand(String email, String phone, String firstName, String lastName) {
        this.email = email;
        this.phone = phone;
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
