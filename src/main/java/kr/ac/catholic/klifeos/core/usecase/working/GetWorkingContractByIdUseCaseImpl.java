package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.mapperdomain.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingContractByIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class GetWorkingContractByIdUseCaseImpl implements GetWorkingContractByIdUseCase {
    private final WorkingContractPort workingContractPort;

    @Override
    public WorkingContractResult execute(Long userId, Long id) {
        WorkingContract workingContract = workingContractPort.getWorkingContractWithJuHyuSuDangContractual(id)
                .orElseThrow(() -> new ResourceNotFoundException("WorkingContract not found"));

        if (!workingContract.getUser().getId().equals(userId)) {
            throw new AccessDeniedException("다른 사용자의 근무 계약을 조회할 권한이 없습니다.");
        }
        return WorkingDomainMapper.toWorkingContractResult(workingContract);
    }
}
