package kr.ac.catholic.klifeos.core.usecase.port.in.auth;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class LoginResult {
    private String username;
    private String accessToken;
    private String refreshToken;

}
