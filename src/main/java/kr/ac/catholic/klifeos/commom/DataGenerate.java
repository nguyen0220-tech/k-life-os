//package kr.ac.catholic.klifeos.commom;
//
//import jakarta.annotation.PostConstruct;
//import kr.ac.catholic.klifeos.user.constant.TopikLevel;
//import kr.ac.catholic.klifeos.user.constant.UserRole;
//import kr.ac.catholic.klifeos.user.constant.Visa;
//import kr.ac.catholic.klifeos.user.data.User;
//import kr.ac.catholic.klifeos.user.data.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//@Component
//@RequiredArgsConstructor
//public class DataGenerate {
//
//    private final PasswordEncoder passwordEncoder;
//    private final UserRepository userRepository;
//
//    @PostConstruct
//    public void init() {
//        User admin = new User();
//        admin.setUsername("admin");
//        admin.setPassword(passwordEncoder.encode("123456"));
//        admin.setEmail("my-app@gmail.com");
//        admin.setPhone("123456789");
//        admin.setFirstName("admin");
//        admin.setLastName("admin");
//        admin.setRole(UserRole.ADMIN);
//        admin.setTopikLevel(TopikLevel.LEVEL_1);
//        admin.setVisa(Visa.D_2_2);
//        admin.setVisaExpire(LocalDate.of(9999, 1, 1));
//        admin.setEnabled(true);
//        admin.setBlocked(false);
//        admin.setCreatedAt(LocalDateTime.now());
//
//        userRepository.save(admin);
//
//        for (int i = 0; i < 10; i++) {
//            User user = new User();
//            user.setUsername("user" + i);
//            user.setPassword(passwordEncoder.encode("123456"));
//            user.setEmail("user-" + i + ".com");
//            user.setPhone("123456789" + i);
//            user.setFirstName("user");
//            user.setLastName("test" + i);
//            user.setRole(UserRole.USER);
//            user.setTopikLevel(TopikLevel.UNKNOW);
//            user.setVisa(Visa.OTHER);
//            user.setVisaExpire(LocalDate.of(9999, 1, 1));
//            user.setEnabled(true);
//            user.setBlocked(false);
//            user.setCreatedAt(LocalDateTime.now());
//
//            if (i == 0) {
//                user.setEnabled(true);
//                user.setBlocked(true);
//            } else if (i == 1) {
//                user.setEnabled(false);
//                user.setBlocked(true);
//            }
//
//            userRepository.save(user);
//        }
//    }
//}
