package kr.ac.catholic.klifeos.auth.data;

import kr.ac.catholic.klifeos.user.data.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountVerifyTokenRepository extends JpaRepository<AccountVerifyToken, Long> {
    Optional<AccountVerifyToken> findByUser(User user);

    @Query("""
            SELECT avt
            FROM AccountVerifyToken avt
            JOIN FETCH avt.user
            WHERE avt.verifyToken = :verifyToken
            """)
    AccountVerifyToken findByVerifyTokenWithUser(@Param("verifyToken") String verifyToken);

    @Modifying
    @Query("""
            DELETE FROM AccountVerifyToken t WHERE t.id = :id
            """)
    void deleteByIdCustom(@Param("id") Long id);
}
