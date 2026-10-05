package kr.ac.catholic.klifeos.core.feature.profile.port.out;

import kr.ac.catholic.klifeos.core.domain.UserAvatar;

import java.util.List;
import java.util.Optional;

public interface UserAvatarPort {
    Optional<UserAvatar> findByUserId(Long userId);

    List<UserAvatar> findAllByUserIds(List<Long> userIds);

    void save(UserAvatar userAvatar);
}
