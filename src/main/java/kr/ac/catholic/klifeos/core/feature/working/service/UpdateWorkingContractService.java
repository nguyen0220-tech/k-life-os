package kr.ac.catholic.klifeos.core.feature.working.service;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.UpdateWorkingContractCommand;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.UpdateWorkingContractUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class UpdateWorkingContractService implements UpdateWorkingContractUseCase {
    private final WorkingContractPort workingContractPort;

    @Override
    public String execute(Long userId, Long contractId, UpdateWorkingContractCommand command) {
        WorkingContract contract = workingContractPort.getWorkingContract(contractId)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found"));

        if (!userId.equals(contract.getUser().getId())) {
            throw new AccessDeniedException("해당자가 아닙니다");
        }

        if (contract.isSame(command.workingPlace(), command.note())) {
            return "근무지 수정되었습니다";
        }

        contract.setWorkingPlace(command.workingPlace());
        contract.setNote(command.note());
        workingContractPort.save(contract);

        return "근무지 수정되었습니다";
    }
}
