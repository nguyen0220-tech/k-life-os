package kr.ac.catholic.klifeos.auth.core;

import kr.ac.catholic.klifeos.auth.dto.LoginRequest;
import kr.ac.catholic.klifeos.auth.dto.LoginResponse;
import kr.ac.catholic.klifeos.commom.HelperUtils;
import kr.ac.catholic.klifeos.commom.response.ApiResponse;
import kr.ac.catholic.klifeos.infrastructure.security.UserDetailsImpl;
import kr.ac.catholic.klifeos.infrastructure.security.jwt.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final LoginAttemptService loginAttemptService;

    public ApiResponse<LoginResponse> login(LoginRequest request) {

        if (loginAttemptService.isBlocked(request.getUsername())) {
            return ApiResponse.fail(HttpStatus.TOO_MANY_REQUESTS.value(), HttpStatus.TOO_MANY_REQUESTS.getReasonPhrase(),
                    "계정이 잠금 상태입니다. 10분 후에 로그인해 주세요.");
        }

        String username = HelperUtils.normalizeUsername(request.getUsername());
        String password = HelperUtils.normalizePassword(request.getPassword());

        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(username, password);

        Authentication auth = authenticationManager.authenticate(token);

        UserDetailsImpl useDetails = (UserDetailsImpl) auth.getPrincipal();

        Objects.requireNonNull(useDetails, "UserDetails must not be null after successful authentication");

        Map<String, Object> claims = getClaims(useDetails);

        String accessToken = jwtUtils.generateAccessToken(useDetails.getUsername(), claims);


        LoginResponse response = new LoginResponse(
                request.getUsername(), "", accessToken
        );

        return ApiResponse.success(HttpStatus.OK.value(), HttpStatus.OK.getReasonPhrase(),
                "Login Successful", response);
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

        System.out.println("userId = " + useDetails.getId() + ", username = " + useDetails.getUsername() + ", role = " + role);
        return claims;
    }
}
