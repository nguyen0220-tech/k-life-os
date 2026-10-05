package kr.ac.catholic.klifeos.adapter.in.web.working.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WorkRecordDTO {
    private Long id;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate workDay;
    private LocalTime breakStartTime;
    private LocalTime breakEndTime;
    private Integer overtimeMinutes;
    private String note;

    private long totalMinutes;
    private long normalMinutes;
    private long nightMinutes;
    private long breakNormalMinutes;
    private long breakNightMinutes;

    private BigDecimal wage;
}