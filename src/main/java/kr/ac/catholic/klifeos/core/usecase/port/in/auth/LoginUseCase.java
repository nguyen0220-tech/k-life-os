package kr.ac.catholic.klifeos.core.usecase.port.in.auth;

import kr.ac.catholic.klifeos.core.usecase.command.LoginCommand;
import kr.ac.catholic.klifeos.core.usecase.result.AuthResult;

public interface LoginUseCase {
    AuthResult execute(LoginCommand command);
}
