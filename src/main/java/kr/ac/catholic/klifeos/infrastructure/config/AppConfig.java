package kr.ac.catholic.klifeos.infrastructure.config;

import kr.ac.catholic.klifeos.core.common.EventPublisherPort;
import kr.ac.catholic.klifeos.core.usecase.auth.*;
import kr.ac.catholic.klifeos.core.usecase.auth.port.in.*;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.*;
import kr.ac.catholic.klifeos.core.usecase.profile.GetAvatarUrlsByUserIdsUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.profile.GetMyProfileUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.profile.UploadAvatarUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.GetAvatarUrlsByUserIdsUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.GetMyProfileUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.UpdateInfoUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.UploadAvatarUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.FileStoragePort;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserAvatarPort;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserProfilePort;
import kr.ac.catholic.klifeos.core.usecase.usermanager.GetUserByIdUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.usermanager.GetUsersUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.GetUsersUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.UpdateInfoUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.out.UserPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public GetUsersUseCase getUsersUseCase(UserPort userPort) {
        return new GetUsersUseCaseImpl(userPort);
    }

    @Bean
    public GetUserByIdUseCaseImpl getUserByIdUseCase(UserPort userPort) {
        return new GetUserByIdUseCaseImpl(userPort);
    }

    @Bean
    public LoginUseCase loginUserUseCase(
            AuthenticationPort authenticationPort,
            LoginAttemptPort loginAttemptPort,
            PasswordEncoderPort passwordEncoderPort,
            TokenGeneratorPort tokenGeneratorPort,
            RefreshTokenPort refreshTokenPort) {

        return new LoginUserUseCaseImpl(
                authenticationPort,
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
            UserPort userPort,
            PasswordEncoderPort encoderPort,
            AccountVerificationPort verificationPort,
            EventPublisherPort publisherPort) {
        return new RegistryUseCaseImpl(userPort, encoderPort, verificationPort, publisherPort);
    }

    @Bean
    public VerificationUseCase verifyTokenUseCase(
            AccountVerificationPort verificationPort,
            UpdateAccountStatusPort updateAccountStatusPort,
            EventPublisherPort publisherPort) {
        return new VerificationUseCaseImpl(verificationPort, updateAccountStatusPort, publisherPort);
    }

    @Bean
    public UploadAvatarUseCase uploadAvatarUseCase(
            UserAvatarPort userAvatarPort, UserProfilePort profilePort, FileStoragePort fileStoragePort) {
        return new UploadAvatarUseCaseImpl(userAvatarPort, profilePort, fileStoragePort);
    }

    @Bean
    public GetMyProfileUseCase getMyProfileUseCase(UserProfilePort profilePort) {
        return new GetMyProfileUseCaseImpl(profilePort);
    }

    @Bean
    public GetAvatarUrlsByUserIdsUseCase getAvatarUrlUseCase(UserAvatarPort userAvatarPort) {
        return new GetAvatarUrlsByUserIdsUseCaseImpl(userAvatarPort);
    }

    @Bean
    public UpdateInfoUseCase updateInfoUseCase(UserProfilePort profilePort) {
        return new UpdateInfoUseCaseImpl(profilePort);
    }
}
