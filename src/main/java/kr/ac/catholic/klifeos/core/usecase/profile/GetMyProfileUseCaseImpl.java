package kr.ac.catholic.klifeos.core.usecase.profile;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.mapperdomain.UserDomainMapper;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.GetMyProfileUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserProfilePort;
import kr.ac.catholic.klifeos.core.result.ProfileResult;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class GetMyProfileUseCaseImpl implements GetMyProfileUseCase {
    private final UserProfilePort profilePort;

    @Override
    public ProfileResult execute(Long userId) {
        User myProfile = profilePort.loadUserProfileById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return UserDomainMapper.toProfileResult(myProfile);
    }
}
