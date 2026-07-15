package kr.ac.catholic.klifeos.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {
    private String username;
    private String avatarUrl;
    private String accessToken;
//    private String refreshToken;
}
