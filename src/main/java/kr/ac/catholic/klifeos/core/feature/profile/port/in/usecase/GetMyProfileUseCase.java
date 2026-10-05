package kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.ProfileResult;

public interface GetMyProfileUseCase {
    ProfileResult execute(Long userId);
}
