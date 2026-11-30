package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.domain.constant.OAuth2Provider;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OAuth2Account {
    private Long id;
    private User user;
    private OAuth2Provider provider;
    private String providerId;
    private String emailAddress;
    private LocalDateTime createdAt;

    public void createNewOAuth2Account(
            User user, OAuth2Provider provider, String providerId,
            String emailAddress) {
        this.user = user;
        this.provider = provider;
        this.providerId = providerId;
        this.emailAddress = emailAddress;
        this.createdAt = LocalDateTime.now();

    }
}
