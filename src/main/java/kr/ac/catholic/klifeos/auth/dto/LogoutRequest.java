package kr.ac.catholic.klifeos.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LogoutRequest {
    @NotBlank(message = "토큰 필수")
    private String refreshToken;
}
