package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.WorkRecordCommand;

public interface CreateNewWorkRecordUseCase {
    String execute(Long userId, WorkRecordCommand command);
}
