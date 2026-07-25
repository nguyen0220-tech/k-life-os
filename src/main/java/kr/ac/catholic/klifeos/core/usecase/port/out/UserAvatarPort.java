package kr.ac.catholic.klifeos.core.usecase.port.out;

import kr.ac.catholic.klifeos.core.domain.UserAvatar;

import java.util.Optional;

public interface UserAvatarPort {
    Optional<UserAvatar> findByUserId(Long userId);

    void save(UserAvatar userAvatar);
}
