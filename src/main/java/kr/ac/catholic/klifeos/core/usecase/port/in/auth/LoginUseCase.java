package kr.ac.catholic.klifeos.core.usecase.port.in.auth;

public interface LoginUseCase {
    LoginResult execute(LoginCommand command);
}
