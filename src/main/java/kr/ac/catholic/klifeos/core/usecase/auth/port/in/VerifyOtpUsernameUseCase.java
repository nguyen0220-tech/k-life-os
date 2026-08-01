package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

public interface VerifyOtpUsernameUseCase {
    String execute(String email, String otp);
}
