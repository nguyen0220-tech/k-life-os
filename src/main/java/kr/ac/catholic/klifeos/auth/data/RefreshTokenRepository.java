package kr.ac.catholic.klifeos.auth.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    @Modifying
    @Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.user.id = :userId AND r.deviceId = :deviceId AND r.revoked = false")
    void revokeByUserIdAndDeviceId(Long userId, String deviceId);

    @Modifying
    @Query("DELETE FROM RefreshToken r WHERE r.refreshToken = :refreshToken")
    int deleteByRefreshToken(@Param("refreshToken") String refreshToken);

    @Query("""
            SELECT rf
            FROM RefreshToken rf
            JOIN FETCH rf.user
            WHERE rf.refreshToken = :refreshToken
            """)
    Optional<RefreshToken> findByRefreshTokenWithUser(@Param("refreshToken") String refreshToken);
}
