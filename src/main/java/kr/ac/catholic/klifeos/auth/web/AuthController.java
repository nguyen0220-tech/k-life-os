//package kr.ac.catholic.klifeos.auth.web;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.validation.Valid;
//import kr.ac.catholic.klifeos.auth.core.AuthService;
//import kr.ac.catholic.klifeos.auth.dto.LoginRequest;
//import kr.ac.catholic.klifeos.auth.dto.RegistryRequest;
//import kr.ac.catholic.klifeos.auth.dto.TokenResponse;
//import kr.ac.catholic.klifeos.commom.response.ApiResponse;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("auth")
//@RequiredArgsConstructor
//public class AuthController {
//
//    private final AuthService authService;
//
//    @PostMapping("registry")
//    public ApiResponse<String> register(@Valid @RequestBody RegistryRequest request) {
//        return authService.register(request);
//    }
//
//    @PostMapping("verify-registry")
//    public ApiResponse<String> verifyRegistry(@RequestParam String token) {
//        return authService.verifyUserByToken(token);
//    }
//
//    @PostMapping("login")
//    public ApiResponse<TokenResponse> login(@Valid @RequestBody LoginRequest loginRequest,
//                                            HttpServletRequest httpRequest, HttpServletResponse httpResponse) {
//        return authService.login(loginRequest, httpRequest, httpResponse);
//    }
//
//    @PostMapping("/refresh")
//    public ApiResponse<TokenResponse> refresh(
//            @CookieValue(name = "refreshToken", required = false) String refreshTokenString,
//            HttpServletResponse httpResponse) {
//
//        return authService.refreshToken(refreshTokenString, httpResponse);
//    }
//
//    @PostMapping("/logout")
//    public ApiResponse<String> logout(
//            @CookieValue(name = "refreshToken", required = false) String refreshToken,
//            HttpServletResponse httpResponse) {
//
//        return authService.logout(refreshToken, httpResponse);
//    }
//}
