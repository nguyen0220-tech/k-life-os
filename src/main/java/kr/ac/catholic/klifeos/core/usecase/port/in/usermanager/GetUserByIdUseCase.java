package kr.ac.catholic.klifeos.core.usecase.port.in.usermanager;

import kr.ac.catholic.klifeos.core.usecase.result.UserResult;

public interface GetUserByIdUseCase {
    UserResult execute(Long id);
}
