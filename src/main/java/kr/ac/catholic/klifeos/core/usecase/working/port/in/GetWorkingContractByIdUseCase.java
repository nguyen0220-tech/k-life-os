package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.result.WorkingContractResult;

public interface GetWorkingContractByIdUseCase {
    WorkingContractResult execute(Long userId, Long id);
}
