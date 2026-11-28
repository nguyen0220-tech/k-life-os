package kr.ac.catholic.klifeos.infrastructure.config.extend;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.UserJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.auth.data.SDataUserRepository;
import kr.ac.catholic.klifeos.core.domain.constant.AcademicYear;
import kr.ac.catholic.klifeos.core.domain.constant.TopikLevel;
import kr.ac.catholic.klifeos.core.domain.constant.UserRole;
import kr.ac.catholic.klifeos.core.domain.constant.Visa;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class ApplicationInitConfig {

    private final PasswordEncoder passwordEncoder;
    private final SDataUserRepository userRepository;

    public ApplicationInitConfig(PasswordEncoder passwordEncoder, SDataUserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @Bean
    public ApplicationRunner applicationRunner() {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                UserJpaEntity admin = new UserJpaEntity();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("123456"));
                admin.setEmail("k-life-os@gmail.com");
                admin.setPhone("123456789");
                admin.setFirstName("admin");
                admin.setLastName("admin");
                admin.setRole(UserRole.ADMIN);
                admin.setTopikLevel(TopikLevel.LEVEL_1);
                admin.setTopikExpire(LocalDate.of(9999, 1, 1));
                admin.setVisa(Visa.D_2_2);
                admin.setVisaExpire(LocalDate.of(9999, 1, 1));
                admin.setAcademicYear(AcademicYear.FIRST_YEAR);
                admin.setCertifiedUniversity(Boolean.TRUE);
                admin.setEnabled(true);
                admin.setIsBlocked(false);
                admin.setCreatedAt(LocalDateTime.now());

                userRepository.save(admin);
            }

            for (int i = 0; i < 10; i++) {
                UserJpaEntity user = new UserJpaEntity();
                user.setUsername("user" + i);
                user.setPassword(passwordEncoder.encode("123456"));
                user.setEmail("user-" + i + ".com");
                user.setPhone("123456789" + i);
                user.setFirstName("user");
                user.setLastName("test" + i);
                user.setRole(UserRole.USER);
                user.setTopikLevel(TopikLevel.UNKNOW);
                user.setVisa(Visa.OTHER);
                user.setVisaExpire(LocalDate.of(9999, 1, 1));
                user.setAcademicYear(AcademicYear.UNKNOWN);
                user.setCertifiedUniversity(Boolean.TRUE);
                user.setEnabled(true);
                user.setIsBlocked(false);
                user.setCreatedAt(LocalDateTime.now());

                if (i == 0) {
                    user.setEnabled(true);
                    user.setIsBlocked(true);
                } else if (i == 1) {
                    user.setEnabled(false);
                    user.setIsBlocked(true);
                }

                if (!userRepository.existsByUsername(user.getUsername())) {
                    userRepository.save(user);

                }

            }
        };
    }
}
