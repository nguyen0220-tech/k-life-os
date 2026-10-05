package kr.ac.catholic.klifeos.core.feature.working.port.in.result;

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
public class WorkRecordResult {
    private Long id;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate workingDay;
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
