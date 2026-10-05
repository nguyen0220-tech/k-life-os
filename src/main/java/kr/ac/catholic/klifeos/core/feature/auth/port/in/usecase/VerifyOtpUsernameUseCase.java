package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

public interface VerifyOtpUsernameUseCase {
    String execute(String email, String otp);
}
