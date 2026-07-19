package kr.ac.catholic.klifeos.adapter.in.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TokenResponse {
    private String username;
    private String accessToken;
//    private String refreshToken;
}
