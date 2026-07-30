package kr.ac.catholic.klifeos.core.usecase.auth.port.out;

import kr.ac.catholic.klifeos.core.domain.User;

public interface UpdateAccountStatusPort {
    void updateAccountStatus(User user);
}
