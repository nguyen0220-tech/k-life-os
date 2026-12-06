package kr.ac.catholic.klifeos.core.feature.maintenance.service;

import kr.ac.catholic.klifeos.core.feature.maintenance.port.in.usecase.DeleteUnactiveUserUseCase;
import kr.ac.catholic.klifeos.core.feature.maintenance.port.out.CleanupExpiredDataPort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.time.Clock;
import java.time.LocalDateTime;

@UseCase
@RequiredArgsConstructor
public class DeleteUnactiveUserService implements DeleteUnactiveUserUseCase {

    private static final int LIMIT_DAY = 15;

    private final Clock clock;
    private final CleanupExpiredDataPort cleanupExpiredDataPort;

    @Override
    public void execute() {
        LocalDateTime expired = LocalDateTime.now(clock)
                .minusDays(LIMIT_DAY);

        cleanupExpiredDataPort.deleteUnactiveUser(expired);
    }
}