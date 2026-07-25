package kr.ac.catholic.klifeos.core.usecase.port.in.usermanager;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.wrapper.PageResult;

public interface GetUsersUseCase {
    PageResult<User> execute(int page, int size);
}