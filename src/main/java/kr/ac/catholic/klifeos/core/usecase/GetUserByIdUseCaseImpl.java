package kr.ac.catholic.klifeos.core.usecase;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.exception.ResourceNotFoundException;
import kr.ac.catholic.klifeos.core.usecase.port.in.usermanager.GetUserByIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.LoadUserPort;

public class GetUserByIdUseCaseImpl implements GetUserByIdUseCase {
    private final LoadUserPort loadUserPort;

    public GetUserByIdUseCaseImpl(LoadUserPort loadUserPort) {
        this.loadUserPort = loadUserPort;
    }

    @Override
    public User execute(Long id) {
        return loadUserPort.getById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
