package kr.ac.catholic.klifeos.core.feature.working.service;

import kr.ac.catholic.klifeos.core.exception.UnauthorizedException;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.working.mapper.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.GetWorkingContractByIdUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class GetWorkingContractByIdService implements GetWorkingContractByIdUseCase {
    private final WorkingContractPort workingContractPort;

    @Override
    public WorkingContractResult execute(Long userId, Long id) {
        if (userId == null) {
            throw new UnauthorizedException("");
        }

        WorkingContract workingContract = workingContractPort.getWorkingContractWithJuHyuSuDangContractual(id)
                .orElseThrow(() -> new ResourceNotFoundException("WorkingContract not found"));

        if (!workingContract.getUser().getId().equals(userId)) {
            throw new AccessDeniedException("다른 사용자의 근무 계약을 조회할 권한이 없습니다.");
        }
        return WorkingDomainMapper.toWorkingContractResult(workingContract);
    }
}
