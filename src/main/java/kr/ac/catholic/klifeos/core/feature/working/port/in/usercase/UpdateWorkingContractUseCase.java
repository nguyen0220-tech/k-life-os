package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.UpdateWorkingContractCommand;

public interface UpdateWorkingContractUseCase {
    String execute(Long userId, Long contractId, UpdateWorkingContractCommand command);
}
