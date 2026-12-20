package kr.ac.catholic.klifeos.adapter.out.listener;

import kr.ac.catholic.klifeos.adapter.out.external.notification.ResendEmailService;
import kr.ac.catholic.klifeos.core.feature.auth.event.FindPasswordEvent;
import kr.ac.catholic.klifeos.core.feature.auth.event.FindUsernameEvent;
import kr.ac.catholic.klifeos.core.feature.auth.event.NewRegistryEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
public class AuthenticationEventListener {
    private final String reactPortLocal; //local
    private final String reactPortVercel; //product
    private final ResendEmailService emailService;

    public AuthenticationEventListener(@Value("${react.port.local}") String reactPortLocal,
                                       @Value("${react.port.vercel}") String reactPortVercel,
                                       ResendEmailService emailService) {
        this.reactPortLocal = reactPortLocal;
        this.reactPortVercel = reactPortVercel;
        this.emailService = emailService;
    }

    @Async
    @EventListener
    public void handleNewRegistryEvent(NewRegistryEvent event) {
        log.info("[Registry] {} 님이 가입했습니다. Email: {}", event.userFullName(), event.userEmail());

        String userFullName = event.userFullName();
        String code = event.code();
        String verificationUrl = reactPortVercel + "/account-verification";

        String body = """
                <div style="background-color: #f4f7f9; padding: 40px 20px; font-family: 'Pretendard', 'Apple SD Gothic Neo', 'Malgun Gothic', sans-serif; color: #333333;">
                    <div style="max-width: 600px; margin: 0 auto; background-color: #ffffff; border-radius: 12px; overflow: hidden; box-shadow: 0 4px 10px rgba(0,0,0,0.05);">
                
                        <!-- Header -->
                        <div style="background-color: #2b6cb0; padding: 35px 30px; text-align: center;">
                            <h1 style="color: #ffffff; margin: 0; font-size: 26px; font-weight: bold; letter-spacing: -0.5px;">KLifeOS</h1>
                        </div>
                
                        <!-- Body -->
                        <div style="padding: 40px 30px;">
                            <h2 style="margin-top: 0; color: #1a202c; font-size: 22px; font-weight: bold;">안녕하세요, %s님!</h2>
                            <p style="color: #4a5568; font-size: 16px; line-height: 1.6; margin-bottom: 20px;">
                                KLifeOS에 가입해 주셔서 진심으로 감사드립니다.<br>
                                안전한 서비스 이용을 위해 아래의 <strong>인증 코드</strong>를 확인하신 후, 인증 페이지에 입력하여 가입을 완료해 주세요.
                            </p>
                
                            <!-- Verification Code Box -->
                            <div style="background-color: #f8fafc; border: 1px dashed #cbd5e1; border-radius: 8px; padding: 25px; text-align: center; margin: 30px 0;">
                                <p style="margin: 0 0 10px 0; font-size: 14px; color: #64748b; font-weight: 600;">이메일 인증 코드</p>
                                <div style="font-size: 36px; font-weight: bold; color: #0f172a; letter-spacing: 6px;">
                                    %s
                                </div>
                            </div>
                
                            <!-- Button -->
                            <div style="text-align: center; margin: 40px 0;">
                                <a href="%s" style="background-color: #2b6cb0; color: #ffffff; padding: 16px 40px; text-decoration: none; border-radius: 8px; font-weight: bold; display: inline-block; font-size: 16px; box-shadow: 0 2px 4px rgba(43, 108, 176, 0.2);">
                                    인증 페이지로 이동하기
                                </a>
                            </div>
                
                            <!-- Fallback Link -->
                            <div style="background-color: #f8fafc; padding: 20px; border-radius: 8px; margin-top: 30px; border: 1px solid #e2e8f0;">
                                <p style="font-size: 13px; color: #718096; margin: 0 0 8px 0; font-weight: 600;">버튼이 작동하지 않나요? 아래 링크를 브라우저에 직접 복사/붙여넣기 하세요.</p>
                                <a href="%s" style="font-size: 13px; color: #2b6cb0; word-break: break-all; text-decoration: underline; line-height: 1.5;">%s</a>
                            </div>
                        </div>
                
                        <!-- Footer -->
                        <div style="background-color: #f8fafc; padding: 25px 30px; text-align: center; border-top: 1px solid #e2e8f0;">
                            <p style="font-size: 12px; color: #a0aec0; margin: 0 0 8px 0; line-height: 1.5;">
                                본 메일은 발신 전용이며, 회신되지 않습니다.<br>
                                본인이 가입을 요청하지 않으셨다면 이 메일을 무시해 주세요.
                            </p>
                            <p style="font-size: 12px; color: #a0aec0; margin: 0; font-weight: bold;">
                                &copy; 2026 Catholic University of Korea. All rights reserved.
                            </p>
                        </div>
                
                    </div>
                </div>
                """.formatted(userFullName, code, verificationUrl, verificationUrl, verificationUrl);


        emailService.sendEmail(
                event.userEmail(),
                "[KLifeOS] 가입을 환영합니다! 이메일 인증 코드를 확인해 주세요.",
                body);
    }

    @Async
    @EventListener
    public void handleFindUsernameEvent(FindUsernameEvent event) {
        String email = event.email();
        String otp = event.otp();
        String verifyUrl = reactPortVercel + "/find-account?email="
                + URLEncoder.encode(email, StandardCharsets.UTF_8);

        String subject = "[KLifeOS] 아이디 찾기 인증번호 안내";

        String body = """
                <div style="font-family: 'Apple SD Gothic Neo', 'Malgun Gothic', sans-serif; max-width: 480px; margin: 0 auto; padding: 32px; color: #1f2937;">
                  <h2 style="color: #2563eb; margin-bottom: 8px;">아이디 찾기</h2>
                  <p style="font-size: 14px; color: #4b5563; line-height: 1.6;">
                    안녕하세요. KLifeOS입니다.<br/>
                    요청하신 아이디 찾기 인증번호를 안내드립니다.
                  </p>
                  <div style="background-color: #f3f4f6; border-radius: 12px; padding: 20px; text-align: center; margin: 24px 0;">
                    <span style="font-size: 28px; font-weight: 700; letter-spacing: 6px; color: #111827;">%s</span>
                  </div>
                  <p style="font-size: 13px; color: #6b7280; line-height: 1.6;">
                    인증번호는 발급 시점으로부터 <strong>10분간</strong> 유효합니다.<br/>
                    아래 버튼을 눌러 인증 페이지로 이동한 뒤 인증번호를 입력해주세요.
                  </p>
                  <div style="text-align: center; margin: 24px 0;">
                    <a href="%s" style="display: inline-block; background-color: #2563eb; color: #ffffff; text-decoration: none; padding: 12px 28px; border-radius: 8px; font-weight: 600; font-size: 14px;">
                      인증 페이지로 이동
                    </a>
                  </div>
                  <p style="font-size: 12px; color: #9ca3af; line-height: 1.6;">
                    본인이 요청하지 않았다면 이 메일을 무시하셔도 됩니다.
                  </p>
                </div>
                """.formatted(otp, verifyUrl);

        emailService.sendEmail(email, subject, body);
    }

    @Async
    @EventListener
    public void handleFindPasswordEvent(FindPasswordEvent event) {
        String email = event.email();
        String otp = event.otp();
        String verifyUrl = reactPortVercel + "/find-account?email="
                + URLEncoder.encode(email, StandardCharsets.UTF_8)
                + "&type=password";

        String subject = "[KLifeOS] 비밀번호 재설정하기 인증번호 안내";

        String body = """
                <div style="font-family: 'Apple SD Gothic Neo', 'Malgun Gothic', sans-serif; max-width: 480px; margin: 0 auto; padding: 32px; color: #1f2937;">
                  <h2 style="color: #2563eb; margin-bottom: 8px;">비밀번호 재설정</h2>
                  <p style="font-size: 14px; color: #4b5563; line-height: 1.6;">
                    안녕하세요. KLifeOS입니다.<br/>
                    요청하신 비밀번호 재설정 인증번호를 안내드립니다.
                  </p>
                  <div style="background-color: #f3f4f6; border-radius: 12px; padding: 20px; text-align: center; margin: 24px 0;">
                    <span style="font-size: 28px; font-weight: 700; letter-spacing: 6px; color: #111827;">%s</span>
                  </div>
                  <p style="font-size: 13px; color: #6b7280; line-height: 1.6;">
                    인증번호는 발급 시점으로부터 <strong>10분간</strong> 유효합니다.<br/>
                    인증 완료 후에는 <strong>5분 이내</strong>에 새 비밀번호를 설정해주셔야 합니다.<br/>
                    아래 버튼을 눌러 인증 페이지로 이동한 뒤 인증번호를 입력해주세요.
                  </p>
                  <div style="text-align: center; margin: 24px 0;">
                    <a href="%s" style="display: inline-block; background-color: #2563eb; color: #ffffff; text-decoration: none; padding: 12px 28px; border-radius: 8px; font-weight: 600; font-size: 14px;">
                      인증 페이지로 이동
                    </a>
                  </div>
                  <p style="font-size: 12px; color: #9ca3af; line-height: 1.6;">
                    본인이 요청하지 않았다면 이 메일을 무시하셔도 됩니다. 비밀번호는 변경되지 않습니다.
                  </p>
                </div>
                """.formatted(otp, verifyUrl);

        emailService.sendEmail(email, subject, body);
    }
}
