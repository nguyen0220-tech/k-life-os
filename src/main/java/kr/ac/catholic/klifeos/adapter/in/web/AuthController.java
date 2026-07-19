package kr.ac.catholic.klifeos.adapter.in.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.dto.LoginRequest;
import kr.ac.catholic.klifeos.adapter.in.dto.TokenResponse;
import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.commom.response.ApiResponse;
import kr.ac.catholic.klifeos.core.usecase.port.in.auth.LoginCommand;
import kr.ac.catholic.klifeos.core.usecase.port.in.auth.LoginResult;
import kr.ac.catholic.klifeos.core.usecase.port.in.auth.LoginUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {
    private final LoginUseCase loginUseCase;

    @PostMapping("login")
    public ApiResponse<TokenResponse> login(
            @Valid @RequestBody LoginRequest loginRequest,
            HttpServletRequest request,
            HttpServletResponse response) {

        String deviceId = request.getHeader("X-Device-ID");
        if (deviceId == null || deviceId.isEmpty()) {
            deviceId = "UNKNOWN-DEVICE";
        }

        LoginCommand command = new LoginCommand(
                HelperUtils.normalizeString(loginRequest.getUsername()),
                HelperUtils.normalizeString(loginRequest.getPassword()),
                deviceId);

        LoginResult loginResult = loginUseCase.execute(command);

        setHttpOnlyCookie(response, loginResult.getRefreshToken());

        TokenResponse tokenResponse = new TokenResponse(
                loginResult.getUsername(), loginResult.getAccessToken());

        return ApiResponse.success("로그인 성공", tokenResponse);

    }

    private static void setHttpOnlyCookie(HttpServletResponse httpResponse, String refreshToken) {
        ResponseCookie cookie = ResponseCookie.from("refreshToken", refreshToken)
                .httpOnly(true)    // JavaScript ở Frontend KHÔNG THỂ đọc được cookie này -> Chống XSS
                .secure(false)     // Set = true nếu chạy HTTPS (trên production bắt buộc phải true)
                .path("/")         // Cookie có hiệu lực trên toàn bộ domain
                .maxAge(3 * 24 * 60 * 60) // Thời gian sống (3 ngày, tính bằng giây)
                .sameSite("Lax")   // Bảo vệ khỏi tấn công CSRF ("Strict" hoặc "Lax")
                .build();
        httpResponse.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
}
