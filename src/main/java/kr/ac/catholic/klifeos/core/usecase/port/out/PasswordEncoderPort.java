package kr.ac.catholic.klifeos.core.usecase.port.out;

public interface PasswordEncoderPort {
    String encode(String password);

    boolean matches(String rawPassword, String encodedPassword);
}
