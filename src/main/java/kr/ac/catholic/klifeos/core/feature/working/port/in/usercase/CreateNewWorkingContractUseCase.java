package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.WorkingContractCommand;

public interface CreateNewWorkingContractUseCase {
    String execute(Long userId, WorkingContractCommand command);
}
