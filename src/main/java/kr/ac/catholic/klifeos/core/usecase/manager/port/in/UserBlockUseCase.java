package kr.ac.catholic.klifeos.core.usecase.manager.port.in;

public interface UserBlockUseCase {
    String execute(Long userId, String reason);
}
