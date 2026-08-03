package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

public interface VerifyOtpPasswordUseCase {
    String execute(String email, String otp);
}
