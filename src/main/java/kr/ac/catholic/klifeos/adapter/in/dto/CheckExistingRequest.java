package kr.ac.catholic.klifeos.adapter.in.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kr.ac.catholic.klifeos.core.enums.CheckExistingType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CheckExistingRequest {
    @NotNull(message = "입력 필수 항목입니다")
    private CheckExistingType type;

    @NotBlank(message = "입력 필수 항목입니다")
    private String info;
}
