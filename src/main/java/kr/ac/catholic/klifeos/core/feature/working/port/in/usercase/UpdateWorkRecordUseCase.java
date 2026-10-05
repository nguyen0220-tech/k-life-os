package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.UpdateWorkRecordCommand;

public interface UpdateWorkRecordUseCase {
    String execute(Long userId, Long recordId, UpdateWorkRecordCommand command);
}
