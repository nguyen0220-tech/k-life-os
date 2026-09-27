package kr.ac.catholic.klifeos.core.usecase.profile.port.in;

import kr.ac.catholic.klifeos.core.command.ChangePasswordCommand;

public interface ChangePasswordUseCase {
    String execute(Long userId, ChangePasswordCommand command, String accessToken);
}
