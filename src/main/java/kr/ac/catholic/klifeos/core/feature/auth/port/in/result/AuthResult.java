package kr.ac.catholic.klifeos.core.feature.auth.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class AuthResult {
    private String username;
    private String accessToken;
    private String refreshToken;

}
