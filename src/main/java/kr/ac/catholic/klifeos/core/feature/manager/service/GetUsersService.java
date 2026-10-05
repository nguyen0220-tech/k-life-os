package kr.ac.catholic.klifeos.core.feature.manager.service;

import kr.ac.catholic.klifeos.core.feature.manager.mapper.UserDomainMapper;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.GetUsersUseCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.UserResult;
import kr.ac.catholic.klifeos.core.shared.result.PageResult;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class GetUsersService implements GetUsersUseCase {
    private final UserPort userPort;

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
