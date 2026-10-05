package kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase;

public interface UserBlockUseCase {
    String execute(Long userId, String reason);
}
