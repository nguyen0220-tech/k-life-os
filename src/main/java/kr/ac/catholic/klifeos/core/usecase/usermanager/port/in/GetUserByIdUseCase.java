package kr.ac.catholic.klifeos.core.usecase.usermanager.port.in;

import kr.ac.catholic.klifeos.core.result.UserResult;

public interface GetUserByIdUseCase {
    UserResult execute(Long id);
}
