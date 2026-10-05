package kr.ac.catholic.klifeos.adapter.in.web.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResetPasswordRequest {
    @NotBlank(message = "필수 항목")
    private String resetToken;

    @NotBlank(message = "필수 항목")
    private String newPassword;

    @NotBlank(message = "필수 항목")
    private String newPasswordConfirm;
}
