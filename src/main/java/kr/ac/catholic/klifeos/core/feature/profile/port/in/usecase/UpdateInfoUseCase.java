package kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateInfoCommand;

public interface UpdateInfoUseCase {
    String execute(Long userId, UpdateInfoCommand command);
}
