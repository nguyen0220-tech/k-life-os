package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

public interface VerificationUseCase {
    String execute(String code);
}
