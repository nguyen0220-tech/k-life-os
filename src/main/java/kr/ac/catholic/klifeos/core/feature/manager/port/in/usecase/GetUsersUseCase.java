package kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.UserResult;
import kr.ac.catholic.klifeos.core.shared.result.PageResult;

public interface GetUsersUseCase {
    PageResult<UserResult> execute(int page, int size);
}