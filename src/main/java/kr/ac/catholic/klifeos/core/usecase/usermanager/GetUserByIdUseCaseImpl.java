package kr.ac.catholic.klifeos.core.usecase.usermanager;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.mapperdomain.UserDomainMapper;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.GetUserByIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.result.UserResult;

@UseCase
public class GetUserByIdUseCaseImpl implements GetUserByIdUseCase {
    private final UserPort userPort;

    public GetUserByIdUseCaseImpl(UserPort userPort) {
        this.userPort = userPort;
    }

    @Override
    public UserResult execute(Long id) {
        User user = userPort.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return UserDomainMapper.toUserResult(user);
    }
}
