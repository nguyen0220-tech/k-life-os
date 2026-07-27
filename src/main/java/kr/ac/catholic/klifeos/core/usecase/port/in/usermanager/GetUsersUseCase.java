package kr.ac.catholic.klifeos.core.usecase.port.in.usermanager;

import kr.ac.catholic.klifeos.core.usecase.result.UserResult;
import kr.ac.catholic.klifeos.core.wrapper.PageResult;

public interface GetUsersUseCase {
    PageResult<UserResult> execute(int page, int size);
}