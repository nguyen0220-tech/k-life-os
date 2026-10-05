package kr.ac.catholic.klifeos.core.feature.manager.service;

import kr.ac.catholic.klifeos.core.feature.manager.mapper.UserDomainMapper;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.GetUserByIdUseCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.UserResult;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class GetUserByIdService implements GetUserByIdUseCase {
    private final UserPort userPort;

    @Override
    public UserResult execute(Long id) {
        User user = userPort.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return UserDomainMapper.toUserResult(user);
    }
}
