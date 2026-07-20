//package kr.ac.catholic.klifeos.auth.core;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import kr.ac.catholic.klifeos.auth.core.event.NewRegistryEvent;
//import kr.ac.catholic.klifeos.adapter.out.persistence.entity.AccountVerifyTokenJpaEntity;
//import kr.ac.catholic.klifeos.auth.data.SDataAccountVerifyTokenRepository;
//import kr.ac.catholic.klifeos.adapter.out.persistence.entity.RefreshTokenJpaEntity;
//import kr.ac.catholic.klifeos.auth.dto.LoginRequest;
//import kr.ac.catholic.klifeos.auth.dto.RegistryRequest;
//import kr.ac.catholic.klifeos.auth.dto.TokenResponse;
//import kr.ac.catholic.klifeos.commom.HelperUtils;
//import kr.ac.catholic.klifeos.commom.response.ApiResponse;
//import kr.ac.catholic.klifeos.infrastructure.exception.AlreadyExistsException;
//import kr.ac.catholic.klifeos.infrastructure.exception.BadRequestException;
//import kr.ac.catholic.klifeos.infrastructure.security.UserDetailsImpl;
//import kr.ac.catholic.klifeos.infrastructure.security.jwt.JwtUtils;
//import kr.ac.catholic.klifeos.core.constant.UserRole;
//import kr.ac.catholic.klifeos.user.data.User;
//import kr.ac.catholic.klifeos.user.data.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.jspecify.annotations.NonNull;
//import org.springframework.context.ApplicationEventPublisher;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseCookie;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDateTime;
//import java.util.*;
//
//@Service
//@RequiredArgsConstructor
//public class AuthService {
//    private final ApplicationEventPublisher publisher;
//    private final AuthenticationManager authenticationManager;
//    private final JwtUtils jwtUtils;
//    private final LoginAttemptService loginAttemptService;
//    private final RefreshTokenService refreshTokenService;
//    private final UserRepository userRepository;
//    private final AccountVerifyTokenService accountVerifyTokenService;
//    private final PasswordEncoder passwordEncoder;
//    private final SDataAccountVerifyTokenRepository accountVerifyTokenRepository;
//
//    @Transactional
//    public ApiResponse<String> register(RegistryRequest request) {
//        String username = HelperUtils.normalizeString(request.getUsername());
//        String password = HelperUtils.normalizeString(request.getPassword());
//        String email = HelperUtils.normalizeEmail(request.getEmail());
//        String phone = HelperUtils.normalizePhone(request.getPhone());
//        String encodedPassword = passwordEncoder.encode(password);
//
//        Optional<User> userOpt = userRepository.findByUsername(username);
//        if (userOpt.isPresent()) {
//            User user = userOpt.get();
//            if (!user.isEnabled()) {
//                verifyUserProcess(user);
//                return ApiResponse.success("이미 등록된 이메일입니다. 최신 정보로 갱신되었으며 인증 이메일을 다시 발송했습니다.");
//
//            } else {
//                throw new AlreadyExistsException("사용중인 계정입니다.아이디나 비밀번호를 잊으신 경우 ID/PW 찾기 기능을 이용하세요. ");
//            }
//        }
//        User newUser = new User();
//
//        newUser.setUserInfo(username, encodedPassword, email, phone, request.getFirstName(), request.getLastName(),
//                UserRole.USER, request.getVisa(), request.getVisaExpire(), request.getTopikLevel(), request.getGpa());
//
//        userRepository.save(newUser);
//        verifyUserProcess(newUser);
//
//        return ApiResponse.success(
//                "회원 가입해 주셔 감사합니다. 이메일 (" + HelperUtils.encodeEmail(request.getEmail()) + ")을 확인해 주세요");
//    }
//
//    private void verifyUserProcess(User user) {
//        AccountVerifyTokenJpaEntity verifyToken = accountVerifyTokenService.createVerifyToken(user);
//        publisher.publishEvent(
//                new NewRegistryEvent(
//                        user.getFirstName() + " " + user.getLastName(),
//                        user.getEmail(),
//                        verifyToken.getVerifyToken(),
//                        verifyToken.getRetry()));
//    }
//
//    @Transactional
//    public ApiResponse<String> verifyUserByToken(String token) {
//        AccountVerifyTokenJpaEntity verifyToken = accountVerifyTokenService.getByVerifyToken(token);
//
//        if (verifyToken == null) {
//            throw new BadRequestException("인증 실패");
//        }
//
//        if (verifyToken.getExpiryDate().isBefore(LocalDateTime.now())) {
//            refreshTokenVerifyAndSend(verifyToken);
//
//            return ApiResponse.fail(HttpStatus.BAD_REQUEST.value(), "TOKEN_EXPIRED",
//                    "인증 기간이 만료되었습니다. 새로 에메일이 발송됩니다.");
//        }
//
//        User user = verifyToken.getUser();
//        if (user.isEnabled()) {
//            return ApiResponse.success("이미 확정된 계정입니다.");
//        }
//
//        user.setEnabled(true);
//        accountVerifyTokenRepository.deleteByIdCustom(verifyToken.getId());
//
//        return ApiResponse.success("새로운 계정이 정상적으로 확정되었습니다");
//    }
//
//    private void refreshTokenVerifyAndSend(AccountVerifyTokenJpaEntity verifyToken) {
//        verifyToken.setVerifyToken(UUID.randomUUID().toString());
//        verifyToken.setCreated(LocalDateTime.now());
//        verifyToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
//        accountVerifyTokenRepository.save(verifyToken);
//
//        User user = verifyToken.getUser();
//        publisher.publishEvent(
//                new NewRegistryEvent(
//                        user.getFirstName() + " " + user.getLastName(),
//                        user.getEmail(),
//                        verifyToken.getVerifyToken(),
//                        verifyToken.getRetry()));
//    }
//
//    public ApiResponse<TokenResponse> login(LoginRequest loginRequest,
//                                            HttpServletRequest httpRequest, HttpServletResponse httpResponse) {
//
//        if (loginAttemptService.isBlocked(loginRequest.getUsername())) {
//            return ApiResponse.fail(HttpStatus.TOO_MANY_REQUESTS.value(), HttpStatus.TOO_MANY_REQUESTS.getReasonPhrase(),
//                    "계정이 잠금 상태입니다. 10분 후에 로그인해 주세요.");
//        }
//
//        String username = HelperUtils.normalizeString(loginRequest.getUsername());
//        String password = HelperUtils.normalizeString(loginRequest.getPassword());
//
//        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(username, password);
//
//        Authentication auth = authenticationManager.authenticate(token);
//
//        UserDetailsImpl useDetails = (UserDetailsImpl) auth.getPrincipal();
//
//        Objects.requireNonNull(useDetails, "UserDetails must not be null after successful authentication");
//
//        TokenResponse response = getLoginResponse(loginRequest, httpRequest, httpResponse, useDetails);
//
//        return ApiResponse.success("로그인 성공", response);
//    }
//
//    /*
//        //FE sẽ cần phải gửi deviceId
//
//                        fetch('/auth/login', {
//                    method: 'POST',
//                    headers: {
//                        'Content-Type': 'application/json',
//                        'X-Device-ID': deviceId // Gửi header này cho Backend
//                    },
//                    body: JSON.stringify({ username, password })
//                })
//         */
//    private @NonNull TokenResponse getLoginResponse(
//            LoginRequest loginRequest,
//            HttpServletRequest httpRequest,
//            HttpServletResponse httpResponse,
//            UserDetailsImpl useDetails) {
//        Map<String, Object> claims = getClaims(useDetails);
//
//        String accessToken = jwtUtils.generateAccessToken(useDetails.getUsername(), claims);
//
//        String deviceId = httpRequest.getHeader("X-Device-ID");
//
//        if (deviceId == null || deviceId.isEmpty()) {
//            deviceId = "UNKNOWN-DEVICE";
//        }
//        String refreshToken = refreshTokenService.createRefreshToken(useDetails.getId(), deviceId);
//
//        setHttpOnlyCookie(httpResponse, refreshToken);
//        return new TokenResponse(loginRequest.getUsername(), accessToken);
//    }
//
//    private static void setHttpOnlyCookie(HttpServletResponse httpResponse, String refreshToken) {
//        ResponseCookie cookie = ResponseCookie.from("refreshToken", refreshToken)
//                .httpOnly(true)    // JavaScript ở Frontend KHÔNG THỂ đọc được cookie này -> Chống XSS
//                .secure(false)     // Set = true nếu chạy HTTPS (trên production bắt buộc phải true)
//                .path("/")         // Cookie có hiệu lực trên toàn bộ domain
//                .maxAge(3 * 24 * 60 * 60) // Thời gian sống (3 ngày, tính bằng giây)
//                .sameSite("Lax")   // Bảo vệ khỏi tấn công CSRF ("Strict" hoặc "Lax")
//                .build();
//        httpResponse.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
//    }
//
//
//    private static @NonNull Map<String, Object> getClaims(UserDetailsImpl useDetails) {
//        Map<String, Object> claims = new HashMap<>();
//
//        claims.put("userId", useDetails.getId());
//        claims.put("username", useDetails.getUsername());
//
//        String role = useDetails.getAuthorities().stream()
//                .map(GrantedAuthority::getAuthority)
//                .filter(Objects::nonNull)
//                .findFirst()
//                .orElse("");
//        claims.put("role", role);
//
//        return claims;
//    }
//
//    @Transactional
//    public ApiResponse<TokenResponse> refreshToken(String refreshTokenStr, HttpServletResponse httpResponse) {
//        RefreshTokenJpaEntity refreshTokenJpaEntity = refreshTokenService.getByRefreshTokenString(refreshTokenStr);
//
//        if (!refreshTokenService.isValid(refreshTokenJpaEntity)) {
//            throw new IllegalStateException("Invalid refresh token");
//        }
//
//        // 재발급
//        User user = refreshTokenJpaEntity.getUser();
//        UserDetailsImpl userDetails = new UserDetailsImpl(user);
//
//        Map<String, Object> claims = getClaims(userDetails);
//        String newAccessToken = jwtUtils.generateAccessToken(user.getUsername(), claims);
//        String newRefreshToken = refreshTokenService.createRefreshToken(
//                user.getId(), refreshTokenJpaEntity.getDeviceId()
//        );
//
//        setHttpOnlyCookie(httpResponse, newRefreshToken);
//        TokenResponse response = new TokenResponse(user.getUsername(), newAccessToken);
//        return ApiResponse.success("refresh token success", response);
//    }
//
//    public ApiResponse<String> logout(String refreshToken, HttpServletResponse httpResponse) {
//        refreshTokenService.deleteRefreshToken(refreshToken);
//        if (refreshToken != null) {
//            ResponseCookie cleanCookie = ResponseCookie.from("refreshToken", "")
//                    .httpOnly(true)
//                    .path("/")
//                    .maxAge(0)
//                    .build();
//            httpResponse.addHeader(HttpHeaders.SET_COOKIE, cleanCookie.toString());
//        }
//
//        return ApiResponse.success("로그아웃 성공");
//    }
//}
