package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.AccountVerifyTokenJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.entity.UserJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SDataAccountVerifyTokenRepository extends JpaRepository<AccountVerifyTokenJpaEntity, Long> {
    Optional<AccountVerifyTokenJpaEntity> findByUserId(Long userId);

    @Query("""
            SELECT avt
            FROM AccountVerifyTokenJpaEntity avt
            JOIN FETCH avt.user
            WHERE avt.verifyToken = :verifyToken
            """)
    AccountVerifyTokenJpaEntity findByVerifyTokenWithUser(@Param("verifyToken") String verifyToken);

    @Modifying
    @Query("""
            DELETE FROM AccountVerifyTokenJpaEntity t WHERE t.id = :id
            """)
    void deleteByIdCustom(@Param("id") Long id);
}
