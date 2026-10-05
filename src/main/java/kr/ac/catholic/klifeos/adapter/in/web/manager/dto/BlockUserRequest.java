package kr.ac.catholic.klifeos.adapter.in.web.manager.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BlockUserRequest {
    @NotBlank(message = "입력 필수 항목입니다")
    private String reason;
}
