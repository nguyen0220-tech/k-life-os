package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.command.WorkingContractCommand;

public interface CreateNewWorkingContractUseCase {
    String execute(Long userId, WorkingContractCommand command);
}
