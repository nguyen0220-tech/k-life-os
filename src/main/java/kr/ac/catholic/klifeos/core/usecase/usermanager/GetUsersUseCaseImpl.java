package kr.ac.catholic.klifeos.core.usecase.usermanager;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.mapperdomain.UserDomainMapper;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.GetUsersUseCase;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.result.UserResult;
import kr.ac.catholic.klifeos.core.result.PageResult;

import java.util.List;

@UseCase
public class GetUsersUseCaseImpl implements GetUsersUseCase {
    private final UserPort userPort;

    public GetUsersUseCaseImpl(UserPort userPort) {
        this.userPort = userPort;
    }

    @Override
    public PageResult<UserResult> execute(int page, int size) {
        PageResult<User> users = userPort.getAll(page, size);

        List<User> userList = users.getResults();

        List<UserResult> results = userList.stream()
                .map(UserDomainMapper::toUserResult)
                .toList();

        return new PageResult<>(results, users.getPage(), users.getSize(), users.isHasNext());
    }
}
