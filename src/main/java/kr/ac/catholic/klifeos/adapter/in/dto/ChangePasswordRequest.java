package kr.ac.catholic.klifeos.adapter.in.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ChangePasswordRequest {
    @NotBlank(message = "입력 필수 항목입니다")
    private String oldPassword;

    @NotBlank(message = "입력 필수 항목입니다")
    private String newPassword;

    @NotBlank(message = "입력 필수 항목입니다")
    private String confirmPassword;
}
