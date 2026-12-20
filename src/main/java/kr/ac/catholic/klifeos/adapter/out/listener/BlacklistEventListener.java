package kr.ac.catholic.klifeos.adapter.out.listener;

import kr.ac.catholic.klifeos.adapter.out.external.notification.ResendEmailService;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataRefreshTokenRepository;
import kr.ac.catholic.klifeos.adapter.out.security.RedisBlackListService;
import kr.ac.catholic.klifeos.core.feature.manager.event.UserBlockedEvent;
import kr.ac.catholic.klifeos.core.feature.manager.event.UserUnblockedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class BlacklistEventListener {
    private final RedisBlackListService blacklistService;
    private final ResendEmailService emailService;
    private final SDataRefreshTokenRepository refreshTokenRepository;

    @EventListener
    @Async
    @Transactional
    public void handleUserBlocked_AddToRedis(UserBlockedEvent event) {

        Long userId = event.userId();
        blacklistService.addToBlacklist(userId);

        refreshTokenRepository.revokeByUserId(userId);

        String email = event.email();
        String reason = event.reason();
        String subject = "[KLifeOS] 계정 잠금 상태 안내";

        String body = """
                <!DOCTYPE html>
                <html lang="ko">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>계정 잠금 안내</title>
                </head>
                <body style="margin: 0; padding: 0; background-color: #f5f6f8; font-family: Arial, 'Malgun Gothic', sans-serif; color: #333333;">
                
                    <div style="max-width: 600px; margin: 40px auto; background-color: #ffffff; border-radius: 12px; overflow: hidden; box-shadow: 0 2px 8px rgba(0,0,0,0.08);">
                
                        <!-- Header -->
                        <div style="padding: 24px 32px; background-color: #111827;">
                            <h1 style="margin: 0; color: #ffffff; font-size: 24px;">
                                KLifeOS
                            </h1>
                        </div>
                
                        <!-- Content -->
                        <div style="padding: 32px;">
                
                            <h2 style="margin-top: 0; color: #111827; font-size: 22px;">
                                계정 잠금 안내
                            </h2>
                
                            <p style="font-size: 15px; line-height: 1.7;">
                                안녕하세요, KLifeOS입니다.
                            </p>
                
                            <p style="font-size: 15px; line-height: 1.7;">
                                회원님의 계정이
                                <strong style="color: #dc2626;">잠금 처리</strong>되었음을 알려드립니다.
                            </p>
                
                            <!-- Account Status -->
                            <div style="margin: 24px 0 12px 0; padding: 18px 20px; background-color: #fef2f2; border-left: 4px solid #dc2626; border-radius: 6px;">
                                <p style="margin: 0 0 8px 0; font-weight: bold; color: #991b1b;">
                                    계정 상태
                                </p>
                                <p style="margin: 0; font-size: 14px; line-height: 1.6; color: #555555;">
                                    현재 계정에 로그인이 제한되어 있으며,
                                    기존 로그인 세션도 종료되었습니다.
                                </p>
                            </div>
                
                            <!-- Block Reason -->
                            <div style="margin: 12px 0 24px 0; padding: 18px 20px; background-color: #f9fafb; border: 1px solid #e5e7eb; border-radius: 6px;">
                                <p style="margin: 0 0 8px 0; font-weight: bold; color: #374151;">
                                    잠금 사유
                                </p>
                                <p style="margin: 0; font-size: 14px; line-height: 1.6; color: #555555;">
                                    %s
                                </p>
                            </div>
                
                            <p style="font-size: 15px; line-height: 1.7;">
                                계정 잠금에 대한 문의가 필요한 경우
                                KLifeOS 관리자에게 문의해 주시기 바랍니다.
                            </p>
                
                            <p style="font-size: 15px; line-height: 1.7;">
                                본인이 요청하지 않은 계정 잠금이라면
                                계정 보안을 위해 관리자에게 즉시 문의해 주세요.
                            </p>
                
                            <!-- Divider -->
                            <hr style="border: 0; border-top: 1px solid #eeeeee; margin: 28px 0;">
                
                            <p style="margin-bottom: 0; font-size: 13px; line-height: 1.6; color: #888888;">
                                본 메일은 KLifeOS 계정 상태 변경에 따라 자동으로 발송되었습니다.<br>
                                본 메일에 회신하지 마시고 관리자에게 문의해 주세요.
                            </p>
                
                        </div>
                
                        <!-- Footer -->
                        <div style="padding: 20px 32px; background-color: #f9fafb; text-align: center;">
                            <p style="margin: 0; font-size: 12px; color: #999999;">
                                © 2026 KLifeOS. All rights reserved.
                            </p>
                        </div>
                
                    </div>
                
                </body>
                </html>
                """.formatted(reason);

        emailService.sendEmail(email, subject, body);
    }

    @Async
    @EventListener
    public void handleUserUnblocked_RemoveFromRedis(UserUnblockedEvent event) {
        blacklistService.removeFromBlacklist(event.userId());
    }
}
