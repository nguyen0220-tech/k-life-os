package kr.ac.catholic.klifeos.adapter.out.persistence;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserAvatarJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.mapperjpa.UserAvatarJpaMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataUserAvatarRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataUserRepository;
import kr.ac.catholic.klifeos.core.domain.UserAvatar;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserAvatarPort;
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
