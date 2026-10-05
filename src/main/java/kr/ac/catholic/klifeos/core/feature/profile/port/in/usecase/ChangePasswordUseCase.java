package kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.ChangePasswordCommand;

public interface ChangePasswordUseCase {
    String execute(Long userId, ChangePasswordCommand command, String accessToken);
}
