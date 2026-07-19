package kr.ac.catholic.klifeos.infrastructure.config;

import kr.ac.catholic.klifeos.core.usecase.LoginUserUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.port.in.auth.LoginUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.in.user.GetUsersUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.*;
import kr.ac.catholic.klifeos.core.usecase.GetUserByIdUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.GetUsersUseCaseImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public GetUsersUseCase getUsersUseCase(LoadUserPort loadUserPort) {
        return new GetUsersUseCaseImpl(loadUserPort);
    }

    @Bean
    public GetUserByIdUseCaseImpl getUserByIdUseCase(LoadUserPort loadUserPort) {
        return new GetUserByIdUseCaseImpl(loadUserPort);
    }

    @Bean
    public LoginUseCase loginUserUseCase(
            LoadUserPort loadUserPort,
            LoginAttemptPort loginAttemptPort,
            PasswordEncoderPort passwordEncoderPort,
            TokenGeneratorPort tokenGeneratorPort,
            RefreshTokenPort refreshTokenPort) {

        return new LoginUserUseCaseImpl(
                loadUserPort,
                loginAttemptPort,
                passwordEncoderPort,
                tokenGeneratorPort,
                refreshTokenPort
        );
    }
}
