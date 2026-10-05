package kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.manager.port.in.result.UserResult;

public interface GetUserByIdUseCase {
    UserResult execute(Long id);
}
