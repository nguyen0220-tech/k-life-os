package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserAvatarJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SDataUserAvatarRepository extends JpaRepository<UserAvatarJpaEntity, Long> {
    Optional<UserAvatarJpaEntity> findByUserId(Long userId);

    @Query("""
            SELECT uv
            FROM UserAvatarJpaEntity uv
            WHERE uv.user.id IN :userIds
            """)
    List<UserAvatarJpaEntity> findAllByUserIds(@Param("userIds") List<Long> userIds);
}
