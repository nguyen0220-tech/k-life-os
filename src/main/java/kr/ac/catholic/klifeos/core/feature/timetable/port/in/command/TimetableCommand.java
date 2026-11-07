package kr.ac.catholic.klifeos.core.feature.timetable.port.in.command;

import kr.ac.catholic.klifeos.core.domain.constant.Semester;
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
public class TimetableCommand {
    private LocalDate startDay;
    private LocalDate endDay;
    private Year year;
    private Semester semester;
}
