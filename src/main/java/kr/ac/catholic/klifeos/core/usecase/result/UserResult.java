package kr.ac.catholic.klifeos.core.usecase.result;

import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.UserRole;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record UserResult(
        Long id,
        String username,
        String email,
        String phone,
        String firstName,
        String lastName,
        UserRole role,
        Visa visa,
        LocalDate visaExpire,
        TopikLevel topikLevel,
        LocalDate topikExpire,
        Float gpa,
        boolean isBlocked,
        boolean enabled,
        LocalDateTime createdAt
) {
}
