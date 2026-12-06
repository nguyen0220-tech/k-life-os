package kr.ac.catholic.klifeos.adapter.out.persistence.auth.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface SDataRefreshTokenRepository extends JpaRepository<RefreshTokenJpaEntity, Long> {

    @Modifying
    @Query("UPDATE RefreshTokenJpaEntity r " +
            "SET r.revoked = true " +
            "WHERE r.user.id = :userId AND r.deviceId = :deviceId AND r.revoked = false")
    void revokeByUserIdAndDeviceId(Long userId, String deviceId);

    @Modifying
    @Query("UPDATE RefreshTokenJpaEntity r " +
            "SET r.revoked = true " +
            "WHERE r.user.id = :userId AND r.revoked = false")
    void revokeByUserId(Long userId);

    @Modifying
    @Query("DELETE FROM RefreshTokenJpaEntity r WHERE r.refreshToken = :token")
    int deleteByRefreshToken(@Param("token") String token);

    @Query("""
            SELECT rf
            FROM RefreshTokenJpaEntity rf
            JOIN FETCH rf.user
            WHERE rf.refreshToken = :token
            """)
    Optional<RefreshTokenJpaEntity> findByRefreshTokenWithUser(@Param("token") String token);

    @Modifying
    @Query("UPDATE RefreshTokenJpaEntity r " +
            "SET r.revoked = true " +
            "WHERE r.user.id = :userId AND r.deviceId != :deviceId AND r.revoked = false")
    void revokeByUserIdAndOtherDeviceId(Long userId, String deviceId);

    @Modifying
    @Query("""
            DELETE FROM RefreshTokenJpaEntity rt
            WHERE rt.revoked = true
               OR rt.expiryDate < :now
            """)
    void deleteInvalidRefreshToken(@Param("now") LocalDateTime now);
}
