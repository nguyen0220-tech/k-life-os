package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.UserRole;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import kr.ac.catholic.klifeos.core.exception.AccountBlockedException;
import kr.ac.catholic.klifeos.core.exception.AccountInactiveException;
import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.RegistryCommand;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
    private static final EnumSet<Visa> languageVisasAndOther = EnumSet.of(
            Visa.D_4_1, Visa.OTHER);
    private static final int PASSWORD_LENGTH_CONDITION = 8;
    private static final Set<Character> SPECIAL_CHARS = Set.of('!', '@', '#', '$', '%');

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

    public void registerWithOAuth2(RegistryCommand command, LocalDateTime createdAt) {
        this.email = command.getEmail();
        this.phone = command.getPhone();
        this.firstName = command.getFirstName();
        this.lastName = command.getLastName();
        this.role = UserRole.USER;
        this.visa = null;
        this.visaExpire = null;
        this.topikLevel = null;
        this.topikExpire = null;
        this.gpa = null;
        this.academicYear = null;
        this.certifiedUniversity = null;
        this.isBlocked = false;
        this.enabled = true;
        this.createdAt = createdAt;
    }


    private void validateVisaExpire(LocalDate visaExpire) {
        LocalDate now = LocalDate.now();
        if (visaExpire.isBefore(now)) {
            throw new BadRequestException("비자 만료일은 과거일 수 없습니다.");
        }
    }

    public void updateTopikExpiration(TopikLevel topikLevel, LocalDate topikExpire) {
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

    public void validateGpaAndAcademicYearByVisa(Visa visa, Float gpa, AcademicYear academicYear) {
        if (languageVisasAndOther.contains(visa)) {
            if (gpa != null || academicYear != AcademicYear.UNKNOWN) {
                throw new BadRequestException("비자 D-4-1이나 기타 비자 경우는 GPA, 힉년 입력이 필요없습니다");
            }
        }
    }

    public void setGpaByVisa(Visa visa, Float gpa) {
        if (languageVisasAndOther.contains(visa)) {
            this.gpa = 0.0F;
        } else {
            this.gpa = gpa;
        }
    }

    public void applyLanguageVisaDefaults(Visa visa) {
        if (languageVisasAndOther.contains(visa)) {
            this.gpa = 0.0F;
            this.academicYear = AcademicYear.UNKNOWN;
        }
    }

    private void setAcademicYearByVisa(Visa visa, AcademicYear academicYear) {
        if (languageVisasAndOther.contains(visa)) {
            this.academicYear = AcademicYear.UNKNOWN;
        } else {
            this.academicYear = academicYear;
        }
    }

    public void validateUserStatus() {
        if (Boolean.TRUE.equals(this.isBlocked)) {
            throw new AccountBlockedException("계정이 잠겼습니다.");
        }

        if (Boolean.FALSE.equals(this.enabled)) {
            throw new AccountInactiveException("계정이 비활성화되었습니다.");
        }
    }

    public boolean isActive() {
        return Boolean.TRUE.equals(this.enabled) &&
                Boolean.FALSE.equals(this.isBlocked);
    }

    public boolean isPasswordValid(String password) {
        if (password.length() < PASSWORD_LENGTH_CONDITION) {
            return true;
        }

        boolean hasLetter = false;
        boolean hasDigit = false;
        boolean hasSpecialChar = false;

        for (char c : password.toCharArray()) {
            if (Character.isSpaceChar(c)) {
                return true;
            }

            if (Character.isLetter(c)) {
                hasLetter = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (SPECIAL_CHARS.contains(c)) {
                hasSpecialChar = true;
            }
        }

        return !hasLetter || !hasDigit || !hasSpecialChar;
    }
}
