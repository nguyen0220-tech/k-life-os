package kr.ac.catholic.klifeos.adapter.in.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class WorkRecordRequest {
    @NotNull(message = "필수 항목")
    private Long workingContractId;

    @NotNull(message = "필수 항목")
    private LocalTime startTime;

    @NotNull(message = "필수 항목")
    private LocalTime endTime;

    @NotNull(message = "필수 항목")
    private LocalDate workingDay;

    @NotNull(message = "필수 항목")
    @Min(value = 0, message = "0 이상이어야 합니다")
    @Max(value = 1000, message = "1000 이하어야 합니다")
    private Integer breakTimeMinutes;

    @NotNull(message = "필수 항목")
    @Min(value = 0, message = "0 이상이어야 합니다")
    @Max(value = 1000, message = "1000 이하어야 합니다")
    private Integer overtimeMinutes;

    private String note;
}
