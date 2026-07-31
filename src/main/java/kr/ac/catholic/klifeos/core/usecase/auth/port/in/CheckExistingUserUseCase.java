package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

import kr.ac.catholic.klifeos.core.command.CheckExistingCommand;
import kr.ac.catholic.klifeos.core.result.CheckExistingResult;

public interface CheckExistingUserUseCase {
    CheckExistingResult execute(CheckExistingCommand command);
}
