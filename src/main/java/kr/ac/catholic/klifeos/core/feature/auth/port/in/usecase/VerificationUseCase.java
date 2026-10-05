package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

public interface VerificationUseCase {
    String execute(String code);
}
