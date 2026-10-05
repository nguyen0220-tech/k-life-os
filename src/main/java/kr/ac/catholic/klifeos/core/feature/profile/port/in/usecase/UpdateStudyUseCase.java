package kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateStudyCommand;

public interface UpdateStudyUseCase {
    String execute(Long userId, UpdateStudyCommand command);
}
