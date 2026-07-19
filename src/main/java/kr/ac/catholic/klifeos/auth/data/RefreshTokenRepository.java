//package kr.ac.catholic.klifeos.auth.data;
//
//import kr.ac.catholic.klifeos.adapter.out.persistence.entity.RefreshTokenJpaEntity;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.Optional;
//
//@Repository
//public interface RefreshTokenRepository extends JpaRepository<RefreshTokenJpaEntity, Long> {
//
//    @Modifying
//    @Query("UPDATE RefreshTokenJpaEntity r SET r.revoked = true WHERE r.user.id = :userId AND r.deviceId = :deviceId AND r.revoked = false")
//    void revokeByUserIdAndDeviceId(Long userId, String deviceId);
//
//    @Modifying
//    @Query("DELETE FROM RefreshTokenJpaEntity r WHERE r.refreshTokenJpaEntity = :refreshTokenJpaEntity")
//    int deleteByRefreshToken(@Param("refreshTokenJpaEntity") String refreshTokenJpaEntity);
//
//    @Query("""
//            SELECT rf
//            FROM RefreshTokenJpaEntity rf
//            JOIN FETCH rf.user
//            WHERE rf.refreshTokenJpaEntity = :refreshTokenJpaEntity
//            """)
//    Optional<RefreshTokenJpaEntity> findByRefreshTokenWithUser(@Param("refreshTokenJpaEntity") String refreshTokenJpaEntity);
//}
