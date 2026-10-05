package kr.ac.catholic.klifeos.core.feature.working.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.DeleteWorkingContractUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class DeleteWorkingContractService implements DeleteWorkingContractUseCase {
    private final WorkingContractPort workingContractPort;

    @Override
    public String execute(Long userId, Long contractId) {
        WorkingContract contract = workingContractPort.getWorkingContract(contractId)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found"));

        if (!userId.equals(contract.getUser().getId())) {
            throw new AccessDeniedException("해당자가 아닙니다");
        }

        workingContractPort.deleteWorkingContractById(contractId);

        return "근무지가 삭제되었습니다";
    }
}
