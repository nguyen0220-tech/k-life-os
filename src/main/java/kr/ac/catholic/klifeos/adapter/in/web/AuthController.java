package kr.ac.catholic.klifeos.adapter.in.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.dto.*;
import kr.ac.catholic.klifeos.adapter.in.web.interceptor.RateLimit;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.RequestToCommandMapper;
import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.core.command.CheckExistingCommand;
import kr.ac.catholic.klifeos.core.command.LoginCommand;
import kr.ac.catholic.klifeos.core.command.RegistryCommand;
import kr.ac.catholic.klifeos.core.command.ResetPasswordCommand;
import kr.ac.catholic.klifeos.core.result.AuthResult;
import kr.ac.catholic.klifeos.core.result.CheckExistingResult;
import kr.ac.catholic.klifeos.core.usecase.auth.port.in.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {
    private final LoginUseCase loginUseCase;
    private final RefreshTokenUseCase refreshTokenUseCase;
    private final LogoutUseCase logoutUseCase;
    private final RegistryUseCase registryUseCase;
    private final CheckExistingUserUseCase checkExistingUserUseCase;
    private final VerificationUseCase verificationUseCase;
    private final FindUsernameUseCase findUsernameUseCase;
    private final VerifyOtpUsernameUseCase verifyOtpUsernameUseCase;
    private final FindPasswordUseCase findPasswordUseCase;
    private final VerifyOtpPasswordUseCase verifyOtpPasswordUseCase;
    private final ResetPasswordUseCase resetPasswordUseCase;

    @RateLimit
    @PostMapping("registry")
    @Transactional
    public ApiResponse<String> register(@Valid @RequestBody RegistryRequest request) {
        RegistryCommand command = RequestToCommandMapper.toRegistryCommand(request);

        String response = registryUseCase.execute(command);

        return ApiResponse.success(response);
    }

    @RateLimit
    @PostMapping("exists")
    public ApiResponse<CheckExistingResponse> checkExistingUser(@Valid @RequestBody CheckExistingRequest request) {
        CheckExistingCommand command = new CheckExistingCommand(
                request.getType(), request.getInfo());

        CheckExistingResult result = checkExistingUserUseCase.execute(command);

        CheckExistingResponse response = new CheckExistingResponse(result.exist());

        return ApiResponse.success(result.message(), response);
    }

    @PostMapping("account-verification")
    public ApiResponse<String> accountVerify(@RequestParam String code) {
        String response = verificationUseCase.execute(code);
        return ApiResponse.success(response);
    }

    @RateLimit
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

        AuthResult authResult = loginUseCase.execute(command);

        setHttpOnlyCookie(request, response, authResult.getRefreshToken());

        TokenResponse tokenResponse = new TokenResponse(
                authResult.getUsername(), authResult.getAccessToken());

        return ApiResponse.success("로그인 성공", tokenResponse);

    }

    private static void setHttpOnlyCookie(HttpServletRequest httpServletRequest,
                                          HttpServletResponse httpResponse,
                                          String refreshToken) {
        // Kiểm tra xem request gốc có phải HTTPS không (được Nginx báo qua header)
        boolean isSecure = "https".equalsIgnoreCase(httpServletRequest.getHeader(
                "X-Forwarded-Proto")) || httpServletRequest.isSecure();

        ResponseCookie cookie = ResponseCookie.from("refreshToken", refreshToken)
                .httpOnly(true)    // JavaScript ở Frontend KHÔNG THỂ đọc được cookie này -> Chống XSS
                .secure(isSecure)     // Set = true nếu chạy HTTPS (trên production bắt buộc phải true)
                .path("/")         // Cookie có hiệu lực trên toàn bộ domain
                .maxAge(3 * 24 * 60 * 60) // Thời gian sống (3 ngày, tính bằng giây)
                .sameSite("None")   // Bảo vệ khỏi tấn công CSRF ("Strict" hoặc "Lax")
                .build();
        httpResponse.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
    /*
    Frontend ở Vercel (domain A) muốn nhận cookie từ Backend ở DuckDNS (domain B),
     BẮT BUỘC phải set .sameSite("None")
    và .secure(true). Nếu để "Lax", trình duyệt sẽ vứt cookie đó đi ngay lập tức
     */

    @RateLimit(limit = 5)
    @PostMapping("/refresh")
    public ApiResponse<TokenResponse> refresh(
            @CookieValue(name = "refreshToken", required = false) String refreshTokenString,
            HttpServletRequest request,
            HttpServletResponse response) {

        AuthResult authResult = refreshTokenUseCase.execute(refreshTokenString);

        setHttpOnlyCookie(request, response, authResult.getRefreshToken());

        TokenResponse tokenResponse = new TokenResponse(
                authResult.getUsername(), authResult.getAccessToken()
        );

        return ApiResponse.success("성공", tokenResponse);
    }

    @PostMapping("logout")
    public ApiResponse<String> logout(
            @CookieValue(name = "refreshToken", required = false) String refreshTokenString,
            HttpServletResponse response) {

        String result = logoutUseCase.execute(refreshTokenString);
        if (refreshTokenString != null) {
            ResponseCookie cleanCookie = ResponseCookie.from("refreshToken", "")
                    .httpOnly(true)
                    .path("/")
                    .maxAge(0)
                    .build();
            response.addHeader(HttpHeaders.SET_COOKIE, cleanCookie.toString());
        }

        return ApiResponse.success(result);
    }

    @PostMapping("find-username/request")
    public ApiResponse<String> forgotUsername(@RequestParam String email) {
        String message = findUsernameUseCase.execute(email);
        return ApiResponse.success(message);
    }

    @PostMapping("find-username/verify")
    public ApiResponse<String> verifyOtpUsername(@Valid @RequestBody VerifyOtpRequest request) {
        String response = verifyOtpUsernameUseCase.execute(
                request.getEmail(), request.getOtp()
        );
        return ApiResponse.success("아이디를 찾았습니다", response);
    }

    @PostMapping("find-password/request")
    public ApiResponse<String> findPassword(@RequestBody @Valid FindPasswordRequest request) {
        String response = findPasswordUseCase.execute(request.getUsername(), request.getEmail());

        return ApiResponse.success(response);
    }

    @PostMapping("find-password/verify")
    public ApiResponse<String> verifyOtpPassword(@RequestBody @Valid VerifyOtpRequest request) {
        String response = verifyOtpPasswordUseCase.execute(request.getEmail(), request.getOtp());

        return ApiResponse.success("비밀번호 설정기간: 5분입니다", response);
    }

    @PostMapping("find-password/reset")
    public ApiResponse<String> resetPassword(@RequestBody @Valid ResetPasswordRequest request) {
        ResetPasswordCommand command = new ResetPasswordCommand(
                request.getResetToken(), request.getNewPassword(), request.getNewPasswordConfirm()
        );
        String response = resetPasswordUseCase.execute(command);

        return ApiResponse.success(response);
    }


}
