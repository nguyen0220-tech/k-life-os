package kr.ac.catholic.klifeos.core.usecase;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.mapperdomain.UserDomainMapper;
import kr.ac.catholic.klifeos.core.usecase.port.in.profile.GetMyProfileUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.LoadUserPort;
import kr.ac.catholic.klifeos.core.usecase.result.ProfileResult;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetMyProfileUseCaseImpl implements GetMyProfileUseCase {
    private final LoadUserPort loadUserPort;

    @Override
    public ProfileResult execute(Long userId) {
        User myProfile = loadUserPort.getById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return UserDomainMapper.toProfileResult(myProfile);
    }
}
