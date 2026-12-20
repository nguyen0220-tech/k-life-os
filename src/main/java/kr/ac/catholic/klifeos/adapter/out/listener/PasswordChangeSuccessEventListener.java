package kr.ac.catholic.klifeos.adapter.out.listener;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataRefreshTokenRepository;
import kr.ac.catholic.klifeos.core.feature.profile.event.ChangePasswordSuccessEvent;
import kr.ac.catholic.klifeos.core.feature.auth.event.ResetPasswordSuccessEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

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

    @Async
    @Transactional
    @EventListener
    public void handleChangePasswordSuccessEvent(ChangePasswordSuccessEvent event) {
        refreshTokenRepository.revokeByUserIdAndOtherDeviceId(event.userId(), event.currentDeviceId());
    }
}
