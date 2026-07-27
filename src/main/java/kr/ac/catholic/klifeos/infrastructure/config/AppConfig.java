package kr.ac.catholic.klifeos.infrastructure.config;

import kr.ac.catholic.klifeos.core.usecase.*;
import kr.ac.catholic.klifeos.core.usecase.port.in.auth.*;
import kr.ac.catholic.klifeos.core.usecase.port.in.profile.GetAvatarUrlsByUserIdsUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.in.profile.GetMyProfileUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.in.profile.UploadAvatarUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.in.usermanager.GetUsersUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.*;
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

    @Bean
    public RefreshTokenUseCase refreshTokenUseCase(RefreshTokenPort refreshTokenPort, TokenGeneratorPort tokenGeneratorPort) {
        return new RefreshTokenUseCaseImpl(refreshTokenPort, tokenGeneratorPort);

    }

    @Bean
    public LogoutUseCase logoutUserUseCase(RefreshTokenPort refreshTokenPort) {
        return new LogoutUseCaseImpl(refreshTokenPort);
    }

    @Bean
    public RegistryUseCase registryUseCase(
            LoadUserPort loadUserPort,
            PasswordEncoderPort encoderPort,
            AccountVerificationPort verificationPort,
            EventPublisherPort publisherPort) {
        return new RegistryUseCaseImpl(loadUserPort, encoderPort, verificationPort, publisherPort);
    }

    @Bean
    public VerificationUseCase verifyTokenUseCase(
            AccountVerificationPort verificationPort,
            LoadUserPort loadUserPort,
            EventPublisherPort publisherPort) {
        return new VerificationUseCaseImpl(verificationPort, loadUserPort, publisherPort);
    }

    @Bean
    public UploadAvatarUseCase uploadAvatarUseCase(
            UserAvatarPort userAvatarPort, LoadUserPort loadUserPort, FileStoragePort fileStoragePort) {
        return new UploadAvatarUseCaseImpl(userAvatarPort, loadUserPort, fileStoragePort);
    }

    @Bean
    public GetMyProfileUseCase getMyProfileUseCase(LoadUserPort loadUserPort) {
        return new GetMyProfileUseCaseImpl(loadUserPort);
    }

    @Bean
    public GetAvatarUrlsByUserIdsUseCase getAvatarUrlUseCase(UserAvatarPort userAvatarPort) {
        return new GetAvatarUrlsByUserIdsUseCaseImpl(userAvatarPort);
    }
}
