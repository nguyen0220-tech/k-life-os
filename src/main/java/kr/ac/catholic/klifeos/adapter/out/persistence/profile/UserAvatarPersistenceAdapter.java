package kr.ac.catholic.klifeos.adapter.out.persistence.profile;

import kr.ac.catholic.klifeos.adapter.out.persistence.profile.data.UserAvatarJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.UserJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.profile.mapper.UserAvatarJpaMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.profile.data.SDataUserAvatarRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataUserRepository;
import kr.ac.catholic.klifeos.core.domain.UserAvatar;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserAvatarPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserAvatarPersistenceAdapter implements UserAvatarPort {
    private final SDataUserAvatarRepository userAvatarRepository;
    private final SDataUserRepository userRepository;

    @Override
    public Optional<UserAvatar> findByUserId(Long userId) {
        return userAvatarRepository.findByUserId(userId)
                .map(UserAvatarJpaMapper::toDomain);

    }

    @Override
    public List<UserAvatar> findAllByUserIds(List<Long> userIds) {
        List<UserAvatarJpaEntity> entities = userAvatarRepository.findAllByUserIds(userIds);

        return entities.stream()
                .map(UserAvatarJpaMapper::toDomain)
                .toList();
    }

    @Override
    public void save(UserAvatar domain) {
        UserAvatarJpaEntity entity = UserAvatarJpaMapper.toEntity(domain);
        UserJpaEntity userEntity = userRepository.getReferenceById(domain.getUser().getId());
        entity.setUser(userEntity);

        userAvatarRepository.save(entity);
    }
}
