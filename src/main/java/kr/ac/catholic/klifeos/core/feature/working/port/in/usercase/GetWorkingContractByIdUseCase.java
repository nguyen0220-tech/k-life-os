package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingContractResult;

public interface GetWorkingContractByIdUseCase {
    WorkingContractResult execute(Long userId, Long id);
}
