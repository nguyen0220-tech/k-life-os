package kr.ac.catholic.klifeos.core.result;

import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;

import java.time.LocalDate;

public record ProfileResult(
        Long id,
        String firstNam,
        String lastName,
        Visa visa,
        LocalDate visaExpire,
        TopikLevel topikLevel,
        LocalDate topikExpire,
        Float gpa,
        AcademicYear academicYear,
        Boolean certifiedUniversity
) {
}
