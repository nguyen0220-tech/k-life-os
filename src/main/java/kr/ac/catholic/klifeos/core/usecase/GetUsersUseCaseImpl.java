package kr.ac.catholic.klifeos.core.usecase;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.usecase.port.in.usermanager.GetUsersUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.LoadUserPort;
import kr.ac.catholic.klifeos.core.wrapper.PageResult;


public class GetUsersUseCaseImpl implements GetUsersUseCase {
    private final LoadUserPort loadUserPort;

    public GetUsersUseCaseImpl(LoadUserPort loadUserPort) {
        this.loadUserPort = loadUserPort;
    }

    @Override
    public PageResult<User> execute(int page, int size) {
        return loadUserPort.getAll(page, size);
    }
}
