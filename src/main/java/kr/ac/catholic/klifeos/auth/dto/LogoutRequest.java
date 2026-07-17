package kr.ac.catholic.klifeos.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LogoutRequest {
    @NotBlank(message = "토큰 필수")
    private String refreshToken;
}
