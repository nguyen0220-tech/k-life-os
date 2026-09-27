package kr.ac.catholic.klifeos.adapter.out.listener;

import jakarta.servlet.http.HttpServletRequest;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataRefreshTokenRepository;
import kr.ac.catholic.klifeos.commom.event.ChangePasswordSuccessEvent;
import kr.ac.catholic.klifeos.commom.event.ResetPasswordSuccessEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PasswordChangeSuccessEventListener {
    private final SDataRefreshTokenRepository refreshTokenRepository;

    @Async
    @EventListener
    public void handleResetPasswordSuccessEvent(ResetPasswordSuccessEvent event) {
        Long userId = event.userId();
        refreshTokenRepository.revokeByUserId(userId);
    }

    @EventListener
    @Async
    public void handleChangePasswordSuccessEvent(ChangePasswordSuccessEvent event) {
    }
}
