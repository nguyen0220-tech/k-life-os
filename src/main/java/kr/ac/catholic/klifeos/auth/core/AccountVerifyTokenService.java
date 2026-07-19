//package kr.ac.catholic.klifeos.auth.core;//package kr.ac.catholic.klifeos.auth.core;
//
//import kr.ac.catholic.klifeos.adapter.out.persistence.entity.AccountVerifyTokenJpaEntity;
//import kr.ac.catholic.klifeos.auth.data.AccountVerifyTokenRepository;
//import kr.ac.catholic.klifeos.user.data.User;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.Optional;
//import java.util.UUID;
//
//@Service
//@RequiredArgsConstructor
//public class AccountVerifyTokenService {
//    private final AccountVerifyTokenRepository verifyTokenRepository;
//
//    protected AccountVerifyTokenJpaEntity getByVerifyToken(String token) {
//        return verifyTokenRepository.findByVerifyTokenWithUser(token);
//    }
//
//    protected AccountVerifyTokenJpaEntity createVerifyToken(User user) {
//        Optional<AccountVerifyTokenJpaEntity> existingToken = verifyTokenRepository.findByUser(user);
//
//        LocalDateTime now = LocalDateTime.now();
//        AccountVerifyTokenJpaEntity verifyToken;
//
//        if (existingToken.isPresent()) {
//            verifyToken = existingToken.get();
//
//            //LAZY RESET
//            if (verifyToken.getCreated().toLocalDate().isBefore(now.toLocalDate())) {
//                verifyToken.setRetry(0);
//            }
//            if (verifyToken.getCreated().isAfter(LocalDateTime.now().minusMinutes(3))) {
//                throw new IllegalStateException("3분 후에 시도해주세요.");
//            }
//
//            final int MAX_RETRY_ONE_DAY = 5;
//            if (verifyToken.getRetry() >= MAX_RETRY_ONE_DAY) {
//                throw new IllegalStateException("5번 이상 시도했으므로 내일 다시 시도해 주세요.");
//            }
//
//            verifyToken.setVerifyToken(UUID.randomUUID().toString());
//            verifyToken.setCreated(LocalDateTime.now());
//            verifyToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
//            verifyToken.setRetry(verifyToken.getRetry() + 1);
//        } else {
//            String token = UUID.randomUUID().toString();
//            verifyToken = new AccountVerifyTokenJpaEntity();
//            verifyToken.setUser(user);
//            verifyToken.setVerifyToken(token);
//            verifyToken.setCreated(LocalDateTime.now());
//            verifyToken.setExpiryDate(LocalDateTime.now().plusMinutes(15));
//        }
//
//        verifyTokenRepository.save(verifyToken);
//
//        return verifyToken;
//    }
//}
