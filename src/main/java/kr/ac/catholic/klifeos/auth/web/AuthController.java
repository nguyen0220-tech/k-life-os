package kr.ac.catholic.klifeos.auth.web;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.auth.core.AuthService;
import kr.ac.catholic.klifeos.auth.dto.LoginRequest;
import kr.ac.catholic.klifeos.auth.dto.LoginResponse;
import kr.ac.catholic.klifeos.commom.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }
}
