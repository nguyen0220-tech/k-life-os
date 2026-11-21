package kr.ac.catholic.klifeos.core.feature.profile.service;

import kr.ac.catholic.klifeos.core.exception.UnauthorizedException;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.profile.mapper.ProfileMapper;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.GetMyProfileUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserProfilePort;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.ProfileResult;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class GetMyProfileService implements GetMyProfileUseCase {
    private final UserProfilePort profilePort;

    @Override
    public ProfileResult execute(Long userId) {
        if (userId == null) {
            throw new UnauthorizedException("");
        }
        User myProfile = profilePort.loadUserProfileById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return ProfileMapper.toProfileResult(myProfile);
    }
}
