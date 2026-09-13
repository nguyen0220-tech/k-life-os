package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.command.UpdateWorkingContractCommand;

public interface UpdateWorkingContractUseCase {
    String execute(Long userId, Long contractId, UpdateWorkingContractCommand command);
}
