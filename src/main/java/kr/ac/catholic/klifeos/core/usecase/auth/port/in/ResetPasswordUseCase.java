package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

import kr.ac.catholic.klifeos.core.command.ResetPasswordCommand;

public interface ResetPasswordUseCase {
    String execute(ResetPasswordCommand command);
}
