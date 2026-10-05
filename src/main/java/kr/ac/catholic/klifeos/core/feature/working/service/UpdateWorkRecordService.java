package kr.ac.catholic.klifeos.core.feature.working.service;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.UpdateWorkRecordCommand;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.UpdateWorkRecordUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkRecordPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class UpdateWorkRecordService implements UpdateWorkRecordUseCase {
    private final WorkRecordPort workRecordPort;

    @Override
    public String execute(Long userId, Long recordId, UpdateWorkRecordCommand command) {
        WorkRecord record = workRecordPort.getWorkRecordById(recordId)
                .orElseThrow(() -> new ResourceNotFoundException("Work record not found"));

        if (!userId.equals(record.getContract().getUser().getId())) {
            throw new AccessDeniedException("해당자가 아닙니다");
        }

        if (record.isSame(command)) {
            return "근무기록이 수정되었습니다";
        }

        record.updateWordRecord(command);
        workRecordPort.save(record);

        return "근무기록이 수정되었습니다";

    }
}
