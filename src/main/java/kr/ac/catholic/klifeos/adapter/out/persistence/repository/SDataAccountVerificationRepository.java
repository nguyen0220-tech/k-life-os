package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.AccountVerificationJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SDataAccountVerificationRepository extends JpaRepository<AccountVerificationJpaEntity, Long> {
    Optional<AccountVerificationJpaEntity> findByUserId(Long userId);

    @Query("""
            SELECT av
            FROM AccountVerificationJpaEntity av
            JOIN FETCH av.user
            WHERE av.code = :code
            """)
    Optional<AccountVerificationJpaEntity> findByCodeWithUser(@Param("code") String code);

    @Modifying
    @Query("""
            DELETE FROM AccountVerificationJpaEntity t WHERE t.id = :id
            """)
    void deleteByIdCustom(@Param("id") Long id);
}
