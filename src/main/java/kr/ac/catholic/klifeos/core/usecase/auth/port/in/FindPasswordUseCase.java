package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

public interface FindPasswordUseCase {
    String execute(String username, String email);
}
