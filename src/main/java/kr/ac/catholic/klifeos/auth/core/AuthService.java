package kr.ac.catholic.klifeos.auth.core;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.catholic.klifeos.auth.data.RefreshToken;
import kr.ac.catholic.klifeos.auth.dto.LoginRequest;
import kr.ac.catholic.klifeos.auth.dto.LogoutRequest;
import kr.ac.catholic.klifeos.auth.dto.TokenResponse;
import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.commom.response.ApiResponse;
import kr.ac.catholic.klifeos.infrastructure.security.UserDetailsImpl;
import kr.ac.catholic.klifeos.infrastructure.security.jwt.JwtUtils;
import kr.ac.catholic.klifeos.user.data.User;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final LoginAttemptService loginAttemptService;
    private final RefreshTokenService refreshTokenService;

    public ApiResponse<TokenResponse> login(LoginRequest loginRequest,
                                            HttpServletRequest httpRequest, HttpServletResponse httpResponse) {

        if (loginAttemptService.isBlocked(loginRequest.getUsername())) {
            return ApiResponse.fail(HttpStatus.TOO_MANY_REQUESTS.value(), HttpStatus.TOO_MANY_REQUESTS.getReasonPhrase(),
                    "계정이 잠금 상태입니다. 10분 후에 로그인해 주세요.");
        }

        String username = HelperUtils.normalizeUsername(loginRequest.getUsername());
        String password = HelperUtils.normalizePassword(loginRequest.getPassword());

        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(username, password);

        Authentication auth = authenticationManager.authenticate(token);

        UserDetailsImpl useDetails = (UserDetailsImpl) auth.getPrincipal();

        Objects.requireNonNull(useDetails, "UserDetails must not be null after successful authentication");

        TokenResponse response = getLoginResponse(loginRequest, httpRequest, httpResponse, useDetails);

        return ApiResponse.success("로그인 성공", response);
    }

    /*
        //FE sẽ cần phải gửi deviceId

                        fetch('/auth/login', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        'X-Device-ID': deviceId // Gửi header này cho Backend
                    },
                    body: JSON.stringify({ username, password })
                })
         */
    private @NonNull TokenResponse getLoginResponse(
            LoginRequest loginRequest,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse,
            UserDetailsImpl useDetails) {
        Map<String, Object> claims = getClaims(useDetails);

        String accessToken = jwtUtils.generateAccessToken(useDetails.getUsername(), claims);

        String deviceId = httpRequest.getHeader("X-Device-ID");

        if (deviceId == null || deviceId.isEmpty()) {
            deviceId = "UNKNOWN-DEVICE";
        }
        String refreshToken = refreshTokenService.createRefreshToken(useDetails.getId(), deviceId);

        setHttpOnlyCookie(httpResponse, refreshToken);
        return new TokenResponse(loginRequest.getUsername(), accessToken);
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


    private static @NonNull Map<String, Object> getClaims(UserDetailsImpl useDetails) {
        Map<String, Object> claims = new HashMap<>();

        claims.put("userId", useDetails.getId());
        claims.put("username", useDetails.getUsername());

        String role = useDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(Objects::nonNull)
                .findFirst()
                .orElse("");
        claims.put("role", role);

        return claims;
    }

    @Transactional
    public ApiResponse<TokenResponse> refreshToken(String refreshTokenStr, HttpServletResponse httpResponse) {
        RefreshToken refreshToken = refreshTokenService.getByRefreshTokenString(refreshTokenStr);

        if (!refreshTokenService.isValid(refreshToken)) {
            throw new IllegalStateException("Invalid refresh token");
        }

        // 재발급
        User user = refreshToken.getUser();
        UserDetailsImpl userDetails = new UserDetailsImpl(user);

        Map<String, Object> claims = getClaims(userDetails);
        String newAccessToken = jwtUtils.generateAccessToken(user.getUsername(), claims);
        String newRefreshToken = refreshTokenService.createRefreshToken(
                user.getId(), refreshToken.getDeviceId()
        );

        setHttpOnlyCookie(httpResponse, newRefreshToken);
        TokenResponse response = new TokenResponse(user.getUsername(), newAccessToken);
        return ApiResponse.success("refresh token success", response);
    }

    public ApiResponse<String> logout(LogoutRequest request) {
        refreshTokenService.deleteRefreshToken(request.getRefreshToken());
        return ApiResponse.success("로그아웃 성공");
    }
}
