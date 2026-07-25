package kr.ac.catholic.klifeos.adapter.out.notification;

import kr.ac.catholic.klifeos.commom.NewRegistryEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UserRegistrationEventListener {
    private final String REACT_PORT;
    private final ResendEmailService emailService;

    public UserRegistrationEventListener(@Value("${react.port}") String reactPort,
                                         ResendEmailService emailService) {
        this.REACT_PORT = reactPort;
        this.emailService = emailService;
    }

    @Async
    @EventListener
    public void handleNewRegistryEvent(NewRegistryEvent event) {
        // Thêm log để dễ dàng tracking
        log.info("[Registry] {} 님이 가입했습니다. Email: {}", event.userFullName(), event.userEmail());

        String userFullName = event.userFullName();
        String verifyUrl = REACT_PORT + "/token=" + event.verifyToken();

        String body = """
                <div style="background-color: #f4f7f9; padding: 40px 20px; font-family: 'Pretendard', 'Apple SD Gothic Neo', 'Malgun Gothic', sans-serif; color: #333333;">
                    <div style="max-width: 600px; margin: 0 auto; background-color: #ffffff; border-radius: 12px; overflow: hidden; box-shadow: 0 4px 10px rgba(0,0,0,0.05);">
                
                        <!-- Header -->
                        <div style="background-color: #2b6cb0; padding: 35px 30px; text-align: center;">
                            <h1 style="color: #ffffff; margin: 0; font-size: 26px; font-weight: bold; letter-spacing: -0.5px;">CUK Booking</h1>
                        </div>
                
                        <!-- Body -->
                        <div style="padding: 40px 30px;">
                            <h2 style="margin-top: 0; color: #1a202c; font-size: 22px; font-weight: bold;">안녕하세요, %s님!</h2>
                            <p style="color: #4a5568; font-size: 16px; line-height: 1.6; margin-bottom: 30px;">
                                KLifeOS에 가입해 주셔서 진심으로 감사드립니다.<br>
                                안전한 서비스 이용을 위해 아래 <strong>[이메일 인증하기]</strong> 버튼을 클릭하여 계정 인증을 완료해 주세요.
                            </p>
                
                            <!-- Button -->
                            <div style="text-align: center; margin: 45px 0;">
                                <a href="%s" style="background-color: #2b6cb0; color: #ffffff; padding: 16px 40px; text-decoration: none; border-radius: 8px; font-weight: bold; display: inline-block; font-size: 16px; box-shadow: 0 2px 4px rgba(43, 108, 176, 0.2);">
                                    이메일 인증하기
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
                """.formatted(userFullName, verifyUrl, verifyUrl, verifyUrl);

        emailService.sendEmail(
                event.userEmail(),
                "[KLifeOS] 가입을 환영합니다! 이메일 인증을 완료해 주세요.",
                body);
    }
}
