package kr.ac.catholic.klifeos.core.usecase.profile.port.in;

import kr.ac.catholic.klifeos.core.command.UpdateVisaCommand;

public interface UpdateVisaUseCase {
    String execute(Long userId, UpdateVisaCommand command);
}
