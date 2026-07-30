package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

import kr.ac.catholic.klifeos.core.command.LoginCommand;
import kr.ac.catholic.klifeos.core.result.AuthResult;

public interface LoginUseCase {
    AuthResult execute(LoginCommand command);
}
