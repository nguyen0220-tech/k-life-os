package kr.ac.catholic.klifeos.core.usecase.auth.port.in;

public interface ResetPasswordUseCase {
    String execute(String resetToken, String newPassword, String confirmPassword);
}
