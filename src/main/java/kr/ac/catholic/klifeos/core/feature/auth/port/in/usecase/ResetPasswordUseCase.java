package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.ResetPasswordCommand;

public interface ResetPasswordUseCase {
    String execute(ResetPasswordCommand command);
}
