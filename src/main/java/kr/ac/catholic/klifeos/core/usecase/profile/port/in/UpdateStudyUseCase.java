package kr.ac.catholic.klifeos.core.usecase.profile.port.in;

import kr.ac.catholic.klifeos.core.command.UpdateStudyCommand;

public interface UpdateStudyUseCase {
    String execute(Long userId, UpdateStudyCommand command);
}
