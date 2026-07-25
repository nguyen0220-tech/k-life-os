package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserAvatarJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SDataUserAvatarRepository extends JpaRepository<UserAvatarJpaEntity, Long> {
    Optional<UserAvatarJpaEntity> findByUserId(Long userId);
}
