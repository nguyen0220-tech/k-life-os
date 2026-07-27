package kr.ac.catholic.klifeos.core.usecase.port.in.profile;

import kr.ac.catholic.klifeos.core.usecase.result.ProfileResult;

public interface GetMyProfileUseCase {
    ProfileResult execute(Long userId);
}
