package kr.ac.catholic.klifeos.adapter.in.web.auth.dto;

import jakarta.validation.constraints.*;
import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RegistryRequest {
    @NotBlank(message = "필수 항목")
    private String username;

    @NotBlank(message = "필수 항목")
    private String password;

    @NotBlank(message = "필수 항목")
    @Email(message = "이메일 형식이 올바르지 않습니다")
    @Pattern(
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "이메일 형식이 올바르지 않습니다")
    private String email;

    @NotBlank(message = "필수 항목")
    @Pattern(regexp = "^[0-9]{9,11}$", message = "휴대폰 번호는 9~11 숫자 입력하세요")
    private String phone;

    @NotEmpty(message = "필수 항목")
    @Pattern(regexp = "^[\\p{L} ]+$", message = "정확한 이름을 입력하세요")
    private String firstName;

    @NotEmpty(message = "필수 항목")
    @Pattern(regexp = "^[\\p{L} ]+$", message = "정확한 이름을 입력하세요")
    private String lastName;

    @NotNull(message = "필수 항목")
    private Visa visa;

    @NotNull(message = "필수 항목")
    private LocalDate visaExpire;

    @NotNull(message = "필수 항목")
    private TopikLevel topikLevel;

    private LocalDate topikExpire;

    @DecimalMin(value = "0.0", message = "다시 확인하세요")
    @DecimalMax(value = "4.5", message = "다시 확인하세요")
    private Float gpa;

    private AcademicYear academicYear;

    @NotNull(message = "필수 항목")
    private Boolean certifiedUniversity;
}
