package kr.ac.catholic.klifeos.core.feature.analysis.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WorkShift {
    private Long id;
    private Long contractId;
    private String workPlace;
    private LocalTime startTime;
    private LocalTime endTime;
    private long durationMinutes;
    private LocalDate workingDay;
    private WorkStatus status;
    private boolean endsNextDay;
    private boolean conflictCourse;
    private boolean conflictShift;
}
