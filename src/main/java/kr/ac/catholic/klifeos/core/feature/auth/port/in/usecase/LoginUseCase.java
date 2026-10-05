package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.LoginCommand;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.AuthResult;

public interface LoginUseCase {
    AuthResult execute(LoginCommand command);
}
