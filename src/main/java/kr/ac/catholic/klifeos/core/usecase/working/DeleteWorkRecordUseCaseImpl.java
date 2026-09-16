package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.DeleteWorkRecordUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkRecordPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class DeleteWorkRecordUseCaseImpl implements DeleteWorkRecordUseCase {
    private final WorkRecordPort workRecordPort;

    @Override
    public String execute(Long userId, Long recordId) {
        WorkRecord record = workRecordPort.getWorkRecordById(recordId)
                .orElseThrow(() -> new ResourceNotFoundException("Work record not found"));

        if (!userId.equals(record.getContract().getUser().getId())) {
            throw new AccessDeniedException("해당자가 아닙니다");
        }

        workRecordPort.deleteWorkRecordById(recordId);
        return "근무기록 이삭제되었습니다";
    }
}
