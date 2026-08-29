package kr.ac.catholic.klifeos.core.usecase.manager.port.in;

import kr.ac.catholic.klifeos.core.result.UserResult;
import kr.ac.catholic.klifeos.core.result.PageResult;

public interface GetUsersUseCase {
    PageResult<UserResult> execute(int page, int size);
}