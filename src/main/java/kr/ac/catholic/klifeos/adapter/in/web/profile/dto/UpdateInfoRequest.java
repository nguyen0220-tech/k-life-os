package kr.ac.catholic.klifeos.adapter.in.web.profile.dto;

import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateInfoRequest {
    @Pattern(regexp = "^[\\p{L} ]+$", message = "정확한 이름을 입력하세요")
    private String firstName;

    @Pattern(regexp = "^[\\p{L} ]+$", message = "정확한 이름을 입력하세요")
    private String lastName;
}
