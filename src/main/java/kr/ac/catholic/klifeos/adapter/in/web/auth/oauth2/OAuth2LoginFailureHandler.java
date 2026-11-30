package kr.ac.catholic.klifeos.adapter.in.web.auth.oauth2;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.catholic.klifeos.adapter.in.shared.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2LoginFailureHandler implements AuthenticationFailureHandler {
    private final OAuth2ResponseWriter responseWriter;

    @Override
    public void onAuthenticationFailure(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull AuthenticationException exception) throws IOException {


        log.warn("OAuth2 authentication failed: {}", exception.getMessage());

        String code = "OAUTH2_AUTHENTICATION_FAILED";
        String message = "소셜 로그인에 실패했습니다.";

        if (exception instanceof OAuth2AuthenticationException oauthException) {

            String errorCode =
                    oauthException.getError().getErrorCode();

            if ("access_denied".equals(errorCode)) {
                code = "OAUTH2_ACCESS_DENIED";
                message = "소셜 로그인 권한이 거부되었습니다.";
            }
        }

        ApiResponse<Void> error = ApiResponse.fail(
                HttpStatus.UNAUTHORIZED.value(),
                code,
                message
        );

        responseWriter.write(
                response,
                HttpStatus.OK.value(),
                error,
                message
        );
    }
}
