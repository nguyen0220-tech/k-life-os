package kr.ac.catholic.klifeos.core.usecase.usermanager.port.out;

import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.result.PageResult;

import java.util.Optional;

public interface UserPort {
    PageResult<User> getAll(int page, int size);

    Optional<User> getById(Long id);

    Optional<User> getByUsername(String username);

    User save(User user);

    User getReferenceById(Long userId);
}
