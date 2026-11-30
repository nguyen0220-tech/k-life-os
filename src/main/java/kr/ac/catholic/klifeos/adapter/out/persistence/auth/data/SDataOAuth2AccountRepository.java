package kr.ac.catholic.klifeos.adapter.out.persistence.auth.data;

import kr.ac.catholic.klifeos.core.domain.constant.OAuth2Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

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
}
