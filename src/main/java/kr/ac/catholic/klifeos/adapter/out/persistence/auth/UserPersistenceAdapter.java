package kr.ac.catholic.klifeos.adapter.out.persistence.auth;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.UserJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.mapper.UserJpaMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataUserRepository;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.feature.auth.port.out.AuthenticationPort;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserProfilePort;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.shared.result.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UserPersistenceAdapter
        implements UserPort, AuthenticationPort, UserProfilePort {

    private final SDataUserRepository repository;

    @Override
    public PageResult<User> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"));
        Page<UserJpaEntity> entityPage = repository.findAll(pageable);

        List<User> domainUsers = entityPage.getContent().stream()
                .map(UserJpaMapper::toDomain)
                .collect(Collectors.toList());

        return new PageResult<>(domainUsers, page, size, entityPage.hasNext());
    }

    @Override
    public Optional<User> getById(Long id) {
        return repository.findById(id)
                .map(UserJpaMapper::toDomain);
    }

    @Override
    public Optional<User> getByUsername(String username) {
        return repository.findByUsername(username)
                .map(UserJpaMapper::toDomain);
    }

    @Override
    public Optional<User> loadUserUsername(String username) {
        return repository.findByUsername(username)
                .map(UserJpaMapper::toDomain);
    }

    @Override
    public Optional<User> findByUsernameAndEmail(String username, String email) {
        return repository.findByUsernameAndEmail(username, email)
                .map(UserJpaMapper::toDomain);
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return repository.findByEmail(email)
                .map(UserJpaMapper::toDomain);
    }

    @Override
    public User save(User user) {
        UserJpaEntity entity = UserJpaMapper.toEntity(user);
        repository.save(entity);

        return UserJpaMapper.toDomain(entity);
    }

    @Override
    public User getReferenceById(Long userId) {
        UserJpaEntity entity = repository.getReferenceById(userId);

        return UserJpaMapper.toDomainProxy(entity);
    }

    @Override
    public void saveProfile(User user) {
        repository.save(UserJpaMapper.toEntity(user));
    }

    @Cacheable(value = "userProfile", key = "#userId", cacheManager = "redisCacheManager")
    @Override
    public Optional<User> loadUserProfileById(Long userId) {
        return this.getById(userId);
    }

    @Override
    public void updateAccountStatus(User user) {
        repository.save(UserJpaMapper.toEntity(user));
    }

    @Override
    public boolean existingByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public boolean existingByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public boolean existingByPhone(String phone) {
        return repository.existsByPhone(phone);
    }
}