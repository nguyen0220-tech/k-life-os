package kr.ac.catholic.klifeos.core.usecase.auth.port.in;


public interface FindUsernameUseCase {
    String execute(String email);
}
