//package kr.ac.catholic.klifeos.auth.core;
//
//import kr.ac.catholic.klifeos.adapter.out.persistence.entity.RefreshTokenJpaEntity;
//import kr.ac.catholic.klifeos.auth.data.RefreshTokenRepository;
//import kr.ac.catholic.klifeos.infrastructure.exception.ResourceNotFoundException;
//import kr.ac.catholic.klifeos.user.data.User;
//import kr.ac.catholic.klifeos.user.data.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//@Service
//@RequiredArgsConstructor
//public class RefreshTokenService {
//    private final RefreshTokenRepository refreshTokenRepository;
//    private final UserRepository userRepository;
//
//    public RefreshTokenJpaEntity getByRefreshTokenString(String refreshTokenString) {
//        return refreshTokenRepository.findByRefreshTokenWithUser(refreshTokenString)
//                .orElseThrow(() -> new ResourceNotFoundException("RefreshTokenJpaEntity not found"));
//    }
//
//    @Transactional
//    public String createRefreshToken(Long userId, String deviceId) {
//        refreshTokenRepository.revokeByUserIdAndDeviceId(userId, deviceId);
//
//        RefreshTokenJpaEntity token = new RefreshTokenJpaEntity();
//        User user = userRepository.getReferenceById(userId);
//        token.setUser(user);
//
//        String refreshToken = UUID.randomUUID().toString();
//        token.setRefreshToken(refreshToken);
//        token.setExpiryDate(LocalDateTime.now().plusDays(3));
//        token.setDeviceId(deviceId);
//
//        refreshTokenRepository.save(token);
//
//        return refreshToken;
//    }
//
//    public boolean isValid(RefreshTokenJpaEntity token) {
//        return !token.isRevoked() && token.getExpiryDate().isAfter(LocalDateTime.now());
//    }
//
//    @Transactional
//    public void deleteRefreshToken(String refreshToken) {
//        int deleted = refreshTokenRepository.deleteByRefreshToken(refreshToken);
//        if (deleted == 0) {
//            throw new IllegalStateException("로그아웃 실패");
//        }
//    }
//}
