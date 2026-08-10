package kr.ac.catholic.klifeos.infrastructure.config;

import kr.ac.catholic.klifeos.core.common.EventPublisherPort;
import kr.ac.catholic.klifeos.core.usecase.auth.*;
import kr.ac.catholic.klifeos.core.usecase.auth.port.in.*;
import kr.ac.catholic.klifeos.core.usecase.auth.port.out.*;
import kr.ac.catholic.klifeos.core.usecase.parttime.CalculateAllowedWorkingHoursUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.parttime.port.in.CalculateAllowedWorkingHoursUseCase;
import kr.ac.catholic.klifeos.core.usecase.parttime.strategy.*;
import kr.ac.catholic.klifeos.core.usecase.profile.*;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.*;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.FileStoragePort;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserAvatarPort;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserProfilePort;
import kr.ac.catholic.klifeos.core.usecase.usermanager.UserBlockUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.usermanager.GetUserByIdUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.usermanager.GetUsersUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.usermanager.UserUnblockUseCaseImpl;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.UserBlockUseCase;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.GetUsersUseCase;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.UserUnblockUserCase;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.out.UserPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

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
            AuthenticationPort authenticationPort,
            EventPublisherPort publisherPort) {
        return new VerificationUseCaseImpl(verificationPort, authenticationPort, publisherPort);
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

    @Bean
    public UpdateVisaUseCase updateVisaUseCase(UserProfilePort profilePort) {
        return new UpdateVisaUseCaseImpl(profilePort);
    }

    @Bean
    public UpdateStudyUseCase updateStudyUseCase(UserProfilePort profilePort) {
        return new UpdateStudyUseCaseImpl(profilePort);
    }

    @Bean
    public CheckExistingUserUseCase checkExistingUserUseCase(AuthenticationPort authenticationPort) {
        return new CheckExistingUserUseCaseImpl(authenticationPort);
    }

    @Bean
    public FindUsernameUseCase forgotUsernameUseCase(
            AuthenticationPort authenticationPort,
            FindUsernamePort findUsernamePort,
            EventPublisherPort publisherPort) {
        return new FindUsernameUseCaseImpl(authenticationPort, findUsernamePort, publisherPort);
    }

    @Bean
    public VerifyOtpUsernameUseCase verifyOtpUsernameUseCase(FindUsernamePort findUsernamePort) {
        return new VerifyOtpUsernameUseCaseImpl(findUsernamePort);
    }

    @Bean
    public FindPasswordUseCase findPasswordUseCase(
            FindPasswordPort findPasswordPort,
            AuthenticationPort authenticationPort,
            EventPublisherPort publisherPort) {
        return new FindPasswordUseCaseImpl(findPasswordPort, authenticationPort, publisherPort);
    }

    @Bean
    public VerifyOtpPasswordUseCase verifyOtpPasswordUseCase(FindPasswordPort findPasswordPort) {
        return new VerifyOtpPasswordUseCaseImpl(findPasswordPort);
    }

    @Bean
    public ResetPasswordUseCase resetPasswordUseCase(
            FindPasswordPort findPasswordPort,
            UserPort userPort,
            PasswordEncoderPort passwordEncoderPort,
            EventPublisherPort publisherPort) {
        return new ResetPasswordUseCaseImpl(findPasswordPort, passwordEncoderPort, userPort, publisherPort);
    }

    @Bean
    public UserBlockUseCase blockUserUseCase(
            UserPort userPort,
            EventPublisherPort publisherPort) {
        return new UserBlockUseCaseImpl(userPort, publisherPort);
    }

    @Bean
    public UserUnblockUserCase userUnblockUserCase(
            UserPort userPort,
            EventPublisherPort publisherPort) {
        return new UserUnblockUseCaseImpl(userPort, publisherPort);
    }

    @Bean
    public CalculateAllowedWorkingHoursHandler associateProgramVisaStrategy() {
        return new AssociateProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursHandler bachelorProgramVisaStrategy() {
        return new BachelorProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursHandler languageProgramVisaStrategy() {
        return new LanguageProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursHandler masterProgramVisaStrategy() {
        return new MasterProgramVisaStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursHandler unknownProgramVisaStrategy() {
        return new UnknownProgramStrategy();
    }

    @Bean
    public CalculateAllowedWorkingHoursUseCase calculateAllowedWorkingHoursUseCase(
            List<CalculateAllowedWorkingHoursHandler> handlers) {
        return new CalculateAllowedWorkingHoursUseCaseImpl(handlers);
    }
}
