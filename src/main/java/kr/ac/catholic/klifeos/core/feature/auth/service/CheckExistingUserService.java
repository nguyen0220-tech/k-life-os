package kr.ac.catholic.klifeos.core.feature.auth.service;

import kr.ac.catholic.klifeos.core.exception.BadRequestException;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.CheckExistingCommand;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.command.CheckExistingType;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.result.CheckExistingResult;
import kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase.CheckExistingUserUseCase;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.AuthenticationPort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.function.Function;

@UseCase
@RequiredArgsConstructor
public class CheckExistingUserService implements CheckExistingUserUseCase {
    private final Map<CheckExistingType, Function<String, CheckExistingResult>> handlers = Map.of(
            CheckExistingType.USERNAME, this::existingByUsername,
            CheckExistingType.EMAIL, this::existingByEmail,
            CheckExistingType.PHONE, this::existingByPhone
    );
    private final AuthenticationPort authenticationPort;

    @Override
    public CheckExistingResult execute(CheckExistingCommand command) {
        String infoCommand = command.getInfo();
        return handlers.getOrDefault(command.getType(), this::unsupported).apply(infoCommand);

    }

    private CheckExistingResult existingByUsername(String username) {
        if (!isValidUsername(username)) {
            throw new BadRequestException("아이디 형식이 올바르지 않습니다");
        }

        boolean exist = authenticationPort.existingByUsername(username);

        String message = buildMessage(
                CheckExistingType.USERNAME, username, exist);

        return new CheckExistingResult(exist, message);
    }

    private boolean isValidUsername(String username) {
        return username.matches("^[a-zA-Z0-9]+$");
    }

    private CheckExistingResult existingByEmail(String email) {
        if (!isValidEmail(email)) {
            throw new BadRequestException("이메일 형식이 올바르지 않습니다");
        }

        boolean exist = authenticationPort.existingByEmail(email);

        String message = buildMessage(
                CheckExistingType.EMAIL, email, exist);

        return new CheckExistingResult(exist, message);
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private CheckExistingResult existingByPhone(String phone) {
        if (!isValidPhone(phone)) {
            throw new BadRequestException("전화번호 형식이 올바르지 않습니다");
        }

        boolean exist = authenticationPort.existingByPhone(phone);

        String message = buildMessage(
                CheckExistingType.PHONE, phone, exist);

        return new CheckExistingResult(exist, message);
    }

    private boolean isValidPhone(String phone) {
        return phone.matches("^01[016789][0-9]{7,8}$");
    }


    private String buildMessage(CheckExistingType type, String info, boolean existing) {

        return existing ?
                info + ": 사용중인 " + type.getDisplayMessage() + "입니다"
                : info + ": 사용가능한 " + type.getDisplayMessage() + "입니다";
    }

    private CheckExistingResult unsupported(String keyword) {
        throw new BadRequestException("지원하지 않는 타입입니다");
    }
}
