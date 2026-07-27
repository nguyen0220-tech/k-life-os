package kr.ac.catholic.klifeos.core.usecase;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.usecase.mapperdomain.UserDomainMapper;
import kr.ac.catholic.klifeos.core.usecase.port.in.usermanager.GetUsersUseCase;
import kr.ac.catholic.klifeos.core.usecase.port.out.LoadUserPort;
import kr.ac.catholic.klifeos.core.usecase.result.UserResult;
import kr.ac.catholic.klifeos.core.wrapper.PageResult;

import java.util.List;


public class GetUsersUseCaseImpl implements GetUsersUseCase {
    private final LoadUserPort loadUserPort;

    public GetUsersUseCaseImpl(LoadUserPort loadUserPort) {
        this.loadUserPort = loadUserPort;
    }

    @Override
    public PageResult<UserResult> execute(int page, int size) {
        PageResult<User> users = loadUserPort.getAll(page, size);

        List<User> userList = users.getResults();

        List<UserResult> results = userList.stream()
                .map(UserDomainMapper::toUserResult)
                .toList();

        return new PageResult<>(results, users.getPage(), users.getSize(), users.isHasNext());
    }
}
