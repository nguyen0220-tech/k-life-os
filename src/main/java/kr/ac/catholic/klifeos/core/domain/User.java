package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.UserRole;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.command.RegistryCommand;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.EnumSet;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
    private static final EnumSet<Visa> languageVisas = EnumSet.of(Visa.D_4_1);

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
    private LocalDate topikExpire;
    private Float gpa;
    private AcademicYear academicYear;
    private Boolean certifiedUniversity;
    private Boolean isBlocked;
    private Boolean enabled;
    private LocalDateTime createdAt;

    public void register(RegistryCommand command) {
        this.username = command.getUsername();
        this.email = command.getEmail();
        this.phone = command.getPhone();
        this.firstName = command.getFirstName();
        this.lastName = command.getLastName();
        this.role = UserRole.USER;
        this.visa = command.getVisa();
        validateVisaExpire(command.getVisaExpire());
        this.visaExpire = command.getVisaExpire();
        this.topikLevel = command.getTopikLevel();
        updateTopikExpiration(command.getTopikLevel(), command.getTopikExpire());
        setGpaByVisa(command.getVisa(), command.getGpa());
        setAcademicYearByVisa(command.getVisa(), command.getAcademicYear());
        this.certifiedUniversity = command.isCertifiedUniversity();
        this.isBlocked = false;
        this.enabled = false;
        this.createdAt = LocalDateTime.now();
    }

    private void validateVisaExpire(LocalDate visaExpire) {
        LocalDate now = LocalDate.now();
        if (visaExpire.isBefore(now)) {
            throw new BadRequestException("비자 만료일은 과거일 수 없습니다.");
        }
    }

    private void updateTopikExpiration(TopikLevel topikLevel, LocalDate topikExpire) {
        if (topikLevel == TopikLevel.UNKNOW) {
            this.topikExpire = null;
        } else {
            if (topikExpire == null) {
                throw new BadRequestException("토픽 유효기간 필수입니다");
            }

            LocalDate now = LocalDate.now();
            if (topikExpire.isBefore(now)) {
                throw new BadRequestException("토픽 유효기간이 지났습니다");
            }
            this.topikExpire = topikExpire;
        }
    }

    public void setGpaByVisa(Visa visa, Float gpa) {
        if (languageVisas.contains(visa)) {
            this.gpa = 0.0F;
        } else {
            this.gpa = gpa;
        }
    }

    public void applyLanguageVisaDefaults(Visa visa) {
        if (languageVisas.contains(visa)) {
            this.gpa = 0.0F;
            this.academicYear = AcademicYear.UNKNOWN;
        }
    }

    private void setAcademicYearByVisa(Visa visa, AcademicYear academicYear) {
        if (languageVisas.contains(visa)) {
            this.academicYear = AcademicYear.UNKNOWN;
        } else {
            this.academicYear = academicYear;
        }
    }

    public void validateUserStatus() {
        if (!this.enabled || this.isBlocked) {
            throw new IllegalStateException("block or unenabled");
        }
    }
}
