package kr.ac.catholic.klifeos.core.usecase;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.mapperdomain.UserDomainMapper;
import kr.ac.catholic.klifeos.core.usecase.port.in.usermanager.GetUserByIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.LoadUserPort;
import kr.ac.catholic.klifeos.core.usecase.result.UserResult;

public class GetUserByIdUseCaseImpl implements GetUserByIdUseCase {
    private final LoadUserPort loadUserPort;

    public GetUserByIdUseCaseImpl(LoadUserPort loadUserPort) {
        this.loadUserPort = loadUserPort;
    }

    @Override
    public UserResult execute(Long id) {
        User user = loadUserPort.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return UserDomainMapper.toUserResult(user);
    }
}
