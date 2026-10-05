package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

public interface FindPasswordUseCase {
    String execute(String username, String email);
}
