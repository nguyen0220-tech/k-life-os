package kr.ac.catholic.klifeos.adapter.in.web.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TokenResponse {
    private String fullName;
    private String accessToken;
}
