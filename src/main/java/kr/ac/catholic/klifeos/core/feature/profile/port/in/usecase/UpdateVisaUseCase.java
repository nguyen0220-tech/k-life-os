package kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateVisaCommand;

public interface UpdateVisaUseCase {
    String execute(Long userId, UpdateVisaCommand command);
}
