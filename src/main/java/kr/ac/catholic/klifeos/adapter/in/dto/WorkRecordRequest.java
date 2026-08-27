package kr.ac.catholic.klifeos.adapter.in.dto;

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

    private Integer breakTimeMinutes;
    private Integer overtimeMinutes;
    private String note;
}
