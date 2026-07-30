package kr.ac.catholic.klifeos.core.usecase.profile.port.in;

import kr.ac.catholic.klifeos.core.command.UpdateInfoCommand;

public interface UpdateInfoUseCase {
    String execute(Long userId, UpdateInfoCommand command);
}
