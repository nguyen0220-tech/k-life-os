package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.command.UpdateWorkRecordCommand;

public interface UpdateWorkRecordUseCase {
    String execute(Long userId, Long recordId, UpdateWorkRecordCommand command);
}
