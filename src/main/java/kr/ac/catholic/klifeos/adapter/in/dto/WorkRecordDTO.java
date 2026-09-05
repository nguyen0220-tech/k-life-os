package kr.ac.catholic.klifeos.adapter.in.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkRecordDTO {
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate workDay;
    private Integer breakTimeMinutes;
    private Integer overtimeMinutes;
    private String note;

    private long totalMinutes;
    private long normalMinutes;
    private long nightMinutes;
}