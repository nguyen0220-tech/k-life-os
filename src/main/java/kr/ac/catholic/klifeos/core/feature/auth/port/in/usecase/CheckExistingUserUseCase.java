package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.CheckExistingCommand;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.CheckExistingResult;

public interface CheckExistingUserUseCase {
    CheckExistingResult execute(CheckExistingCommand command);
}
