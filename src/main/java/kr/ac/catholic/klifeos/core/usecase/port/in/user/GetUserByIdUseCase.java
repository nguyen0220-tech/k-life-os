package kr.ac.catholic.klifeos.core.usecase.port.in.user;

import kr.ac.catholic.klifeos.core.domain.User;

public interface GetUserByIdUseCase {
    User execute(Long id);
}
