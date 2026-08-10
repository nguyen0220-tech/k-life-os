package kr.ac.catholic.klifeos.core.usecase.usermanager.port.in;

public interface UserBlockUseCase {
    String execute(Long userId, String reason);
}
