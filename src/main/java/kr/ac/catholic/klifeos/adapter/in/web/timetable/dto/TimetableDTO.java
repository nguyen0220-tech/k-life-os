package kr.ac.catholic.klifeos.adapter.in.web.timetable.dto;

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
public class TimetableDTO {
    private Long id;
    private LocalDate startDate;
    private LocalDate endDate;
    private Year year;
    private String semester;
    private boolean ongoing;
}
