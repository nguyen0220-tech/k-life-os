package kr.ac.catholic.klifeos.adapter.out.persistence.auth.data;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.projection.DailyCountProjection;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.projection.SignupSummaryProjection;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.projection.VisaDistributionProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SDataUserRepository extends JpaRepository<UserJpaEntity, Long> {
    Optional<UserJpaEntity> findByUsername(String username);

    Optional<UserJpaEntity> findByEmail(String email);

    Optional<UserJpaEntity> findByUsernameAndEmail(String username, String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    @Query(value = """
            SELECT
                COUNT(*) AS "totalUsers",
                COUNT(*) FILTER (
                    WHERE created_at >= :todayStart
                ) AS "todaySignups",
                COUNT(*) FILTER (
                    WHERE enabled = false
                ) AS "pendingEmailVerificationCount"
            FROM users
            WHERE created_at >= :from
              AND created_at < :endExclusive
            """, nativeQuery = true)
    SignupSummaryProjection findSignupSummaryProjection(
            @Param("from") LocalDateTime from,
            @Param("endExclusive") LocalDateTime endExclusive,
            @Param("todayStart") LocalDateTime todayStart
    );

    @Query(value = """
            SELECT
                DATE(created_at) AS "date",
                COUNT(*) AS "count"
            FROM users
            WHERE created_at >= :from
              AND created_at < :to
            GROUP BY DATE(created_at)
            ORDER BY DATE(created_at)
            """, nativeQuery = true)
    List<DailyCountProjection> findDailyCountProjection(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );


    @Query(value = """
            SELECT
                visa AS "visa",
                COUNT(*) AS "count"
            FROM users
            WHERE created_at >= :from
              AND created_at < :to
            GROUP BY visa
            """, nativeQuery = true)
    List<VisaDistributionProjection> findVisaDistributionProjection(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to
    );

    @Modifying
    @Query("""
            DELETE FROM UserJpaEntity u
            WHERE u.enabled = false
              AND u.createdAt <= :expired
            """)
    void deleteUnactiveUser(@Param("expired") LocalDateTime expired);
}
