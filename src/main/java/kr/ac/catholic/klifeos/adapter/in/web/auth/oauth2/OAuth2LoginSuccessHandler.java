package kr.ac.catholic.klifeos.adapter.in.web.auth.oauth2;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kr.ac.catholic.klifeos.adapter.in.shared.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.shared.HttpCookieUtils;
import kr.ac.catholic.klifeos.adapter.in.web.auth.dto.TokenResponse;
import kr.ac.catholic.klifeos.core.domain.constant.OAuth2Provider;
import kr.ac.catholic.klifeos.core.exception.AccountBlockedException;
import kr.ac.catholic.klifeos.core.exception.AccountInactiveException;
import kr.ac.catholic.klifeos.core.exception.AccountLinkRequiredException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.OAuth2LoginCommand;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.AuthResult;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.OAuth2LoginUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
public class OAuth2LoginSuccessHandler implements AuthenticationSuccessHandler {
    private static final String DEVICE_ID_HEADER = "X-Device-ID";
    private static final String UNKNOWN_DEVICE = "UNKNOWN-DEVICE";

    private final OAuth2LoginUseCase oAuth2LoginUseCase;
    private final HttpCookieUtils httpCookieUtils;
    private final OAuth2ResponseWriter responseWriter;

    @Override
    public void onAuthenticationSuccess(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull Authentication authentication
    ) throws IOException {
        try {
            OAuth2LoginCommand command = getOAuth2LoginCommand(authentication);

            String deviceId = request.getHeader(DEVICE_ID_HEADER);

            if (deviceId == null || deviceId.isBlank()) {
                deviceId = UNKNOWN_DEVICE;
            }

            AuthResult result = oAuth2LoginUseCase.execute(command, deviceId);

            httpCookieUtils.setRefreshTokenCookie(
                    response,
                    result.getRefreshToken(),
                    HttpCookieUtils.REFRESH_TOKEN_MAX_AGE_SECONDS
            );

            ApiResponse<TokenResponse> tokenResponse =
                    ApiResponse.success(
                            "구글 로그인이 완료되었습니다.",
                            new TokenResponse(
                                    result.getUsername(),
                                    result.getAccessToken()
                            )
                    );

            responseWriter.write(
                    response,
                    HttpStatus.OK.value(),
                    tokenResponse,
                    "Google 로그인에 성공했습니다. 이 창을 닫아주세요."
            );

        } catch (AccountLinkRequiredException e) {

            writeError(
                    response,
                    HttpStatus.CONFLICT,
                    "ACCOUNT_LINK_REQUIRED",
                    e.getMessage()
            );

        } catch (AccountBlockedException e) {

            writeError(
                    response,
                    HttpStatus.FORBIDDEN,
                    "ACCOUNT_BLOCKED",
                    e.getMessage()
            );

        } catch (AccountInactiveException e) {

            writeError(
                    response,
                    HttpStatus.FORBIDDEN,
                    "ACCOUNT_INACTIVE",
                    e.getMessage()
            );

        } catch (Exception e) {

            log.error("OAuth2 login processing failed", e);

            writeError(
                    response,
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "OAUTH2_LOGIN_FAILED",
                    "구글 로그인 처리 중 오류가 발생했습니다."
            );
        }
    }

    private OAuth2LoginCommand getOAuth2LoginCommand(Authentication authentication) {
        if (!(authentication.getPrincipal() instanceof OidcUser oidcUser)) {
            throw new IllegalStateException("유효하지 않은 OIDC 인증 정보입니다.");
        }

        String providerId = oidcUser.getSubject();
        String email = oidcUser.getEmail();

        if (providerId == null || providerId.isBlank()
                || email == null || email.isBlank()) {
            throw new IllegalStateException("구글 계정에 필수 정보가 누락되었습니다.");
        }

        if (!Boolean.TRUE.equals(oidcUser.getEmailVerified())) {
            throw new IllegalStateException("구글 계정 이메일이 인증되지 않았습니다.");
        }

        return new OAuth2LoginCommand(
                OAuth2Provider.GOOGLE,
                providerId,
                email,
                oidcUser.getGivenName(),
                oidcUser.getFamilyName(),
                oidcUser.getPicture(),
                oidcUser.getPhoneNumber()
        );
    }

    private void writeError(
            HttpServletResponse response,
            HttpStatus status,
            String code,
            String message
    ) throws IOException {

        ApiResponse<Void> error = ApiResponse.fail(
                status.value(),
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