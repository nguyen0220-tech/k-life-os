package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.command.UpdateWorkingContractCommand;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.UpdateWorkingContractUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

import java.util.Objects;

@UseCase
@RequiredArgsConstructor
public class UpdateWorkingContractUseCaseImpl implements UpdateWorkingContractUseCase {
    private final WorkingContractPort workingContractPort;

    @Override
    public String execute(Long userId, Long contractId, UpdateWorkingContractCommand command) {
        WorkingContract contract = workingContractPort.getById(contractId)
                .orElseThrow(() -> new ResourceNotFoundException("Contract not found"));

        if (!userId.equals(contract.getUser().getId())) {
            throw new AccessDeniedException("해당자가 아닙니다");
        }

        if (isSame(contract, command.workingPlace(), command.note())) {
            return "근무지 수정되었습니다";
        }

        contract.setWorkingPlace(command.workingPlace());
        contract.setNote(command.note());
        workingContractPort.save(contract);

        return "근무지 수정되었습니다";
    }

    private boolean isSame(
            WorkingContract contract,
            String workingPlace,
            String note) {
        return Objects.equals(contract.getWorkingPlace(), workingPlace)
                && Objects.equals(contract.getNote(), note);
    }
}
