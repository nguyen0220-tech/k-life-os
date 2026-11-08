package kr.ac.catholic.klifeos.core.feature.timetable.port.in.result;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Year;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TimetableResult {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private Year year;
    private String semester;
    private boolean ongoing;
}
