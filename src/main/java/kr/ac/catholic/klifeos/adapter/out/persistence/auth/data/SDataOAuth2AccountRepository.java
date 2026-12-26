package kr.ac.catholic.klifeos.adapter.out.persistence.auth.data;

import kr.ac.catholic.klifeos.core.domain.constant.OAuth2Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SDataOAuth2AccountRepository extends JpaRepository<OAuth2AccountJpaEntity, Long> {
    @Query("""
            SELECT ouc
            FROM OAuth2AccountJpaEntity ouc
            JOIN FETCH ouc.user
            WHERE ouc.provider = :provider AND ouc.providerId = :providerId
            """)
    Optional<OAuth2AccountJpaEntity> findOAuthAccountWithUserByProviderAndProviderId(
            @Param("provider") OAuth2Provider provider,
            @Param("providerId") String providerId
    );

    @Query("""
            SELECT COUNT(ou)
            FROM OAuth2AccountJpaEntity ou
            WHERE ou.createdAt >= :from
              AND ou.createdAt < :to
            """)
    long countByCreatedAtRange(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );

    boolean existsByUser_Id(Long userId);

    @Query("""
            select oa
            FROM OAuth2AccountJpaEntity oa
            WHERE oa.user.id IN :ids
            """)
    List<OAuth2AccountJpaEntity> findAllByUserIds(@Param("ids") List<Long> ids);
}
