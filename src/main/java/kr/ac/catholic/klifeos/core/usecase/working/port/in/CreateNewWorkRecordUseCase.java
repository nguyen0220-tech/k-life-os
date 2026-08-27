package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.command.WorkRecordCommand;

public interface CreateNewWorkRecordUseCase {
    String execute(Long userId, WorkRecordCommand command);
}
