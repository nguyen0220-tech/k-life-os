package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.command.WorkRecordCommand;
import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkRecord;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.exception.AccessDeniedException;
import kr.ac.catholic.klifeos.core.exception.AlreadyExistsException;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.CreateNewWorkRecordUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkRecordPort;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class CreateNewWorkRecordUseCaseImpl implements CreateNewWorkRecordUseCase {
    private final WorkingContractPort workingContractPort;
    private final WorkRecordPort workRecordPort;

    @Override
    public String execute(Long userId, WorkRecordCommand command) {
        Long contractId = command.workingContractId();

        boolean existTodayRecord = workRecordPort.existingTodayRecord(contractId, command.workingDay());
        if (existTodayRecord) {
            throw new AlreadyExistsException("이미 기록되었습니다");
        }

        WorkingContract workingContract = workingContractPort.getWorkingContract(contractId)
                .orElseThrow(() -> new ResourceNotFoundException("working contract not found"));

        if (!userId.equals(workingContract.getUser().getId())) {
            throw new AccessDeniedException("다른 사용자의 근무 계약을 접근 권한이 없습니다.");
        }

        WorkRecord newWorkRecord = new WorkRecord();
        newWorkRecord.setContract(workingContract);
        newWorkRecord.createNewRecord(
                command.startTime(), command.endTime(), command.workingDay(),
                command.breakStartTime(), command.breakEndTime(),
                command.overtimeMinutes(), command.note());

        workRecordPort.save(newWorkRecord);

        return "새로 근무일 기록되었습니다";
    }
}
