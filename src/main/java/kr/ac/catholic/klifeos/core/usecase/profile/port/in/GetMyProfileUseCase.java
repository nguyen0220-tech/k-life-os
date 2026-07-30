package kr.ac.catholic.klifeos.core.usecase.profile.port.in;

import kr.ac.catholic.klifeos.core.result.ProfileResult;

public interface GetMyProfileUseCase {
    ProfileResult execute(Long userId);
}
