package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@AllArgsConstructor
@Getter
@Setter
public class UpdateWorkRecordRequest {
    @NotNull(message = "필수 항목")
    private LocalTime startTime;

    @NotNull(message = "필수 항목")
    private LocalTime endTime;

    private LocalTime breakStartTime;
    private LocalTime breakEndTime;

    @NotNull(message = "필수 항목")
    @Min(value = 0, message = "0 이상이어야 합니다")
    @Max(value = 1000, message = "1000 이하어야 합니다")
    private Integer overtimeMinutes;
    private String note;
}
