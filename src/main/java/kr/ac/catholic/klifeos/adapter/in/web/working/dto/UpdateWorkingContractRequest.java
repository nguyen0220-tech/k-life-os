package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class UpdateWorkingContractRequest {
    @NotNull(message = "필수 항목")
    private String workingPlace;

    private String note;
}
