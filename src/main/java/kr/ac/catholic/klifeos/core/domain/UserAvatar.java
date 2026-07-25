package kr.ac.catholic.klifeos.core.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserAvatar {
    private Long id;
    private User user;
    private String avatarUrl;
    private String publicId;
    private LocalDateTime createdAt;

    public void setAvatar(String avatarUrl, String publicId) {
        this.avatarUrl = avatarUrl;
        this.publicId = publicId;
        this.createdAt = LocalDateTime.now();
    }
}
