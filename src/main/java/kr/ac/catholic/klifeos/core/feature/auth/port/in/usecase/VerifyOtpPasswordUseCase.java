package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

public interface VerifyOtpPasswordUseCase {
    String execute(String email, String otp);
}
