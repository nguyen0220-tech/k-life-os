package kr.ac.catholic.klifeos.core.feature.auth.port.in.result;

import kr.ac.catholic.klifeos.core.domain.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@AllArgsConstructor
@Getter
@Setter
public class FindPasswordResult {
    private User user;
    private String otp;
    private int failedAttempts;
}
