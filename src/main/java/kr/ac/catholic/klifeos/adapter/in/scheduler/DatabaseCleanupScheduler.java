package kr.ac.catholic.klifeos.adapter.in.scheduler;

import kr.ac.catholic.klifeos.core.feature.maintenance.port.in.usecase.DeleteInvalidRefreshTokenUseCase;
import kr.ac.catholic.klifeos.core.feature.maintenance.port.in.usecase.DeleteUnactiveUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DatabaseCleanupScheduler {
    private final DeleteInvalidRefreshTokenUseCase deleteInvalidRefreshTokenUseCase;
    private final DeleteUnactiveUserUseCase deleteUnactiveUserUseCase;

    @Scheduled(cron = "0 30 01 * * *")
    public void cleanupToken() {
        deleteInvalidRefreshTokenUseCase.execute();
    }

    @Scheduled(cron = "0 44 11 * * *")
    public void cleanupUsers() {
        deleteUnactiveUserUseCase.execute();
    }
}
