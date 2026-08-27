package kr.ac.catholic.klifeos.core.domain;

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
public class WorkRecord {
    private Long id;
    private WorkingContract contract;

    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate workingDay;

    private Integer breakTimeMinutes;
    private Integer overtimeMinutes;

    private String note;

    public void createNewRecord(LocalTime startTime, LocalTime endTime, LocalDate workingDay,
                                Integer breakTimeMinutes, Integer overtimeMinutes, String note) {

        this.startTime = startTime;
        this.endTime = endTime;
        this.workingDay = workingDay;
        this.breakTimeMinutes = breakTimeMinutes;
        this.overtimeMinutes = overtimeMinutes;
        this.note = note;
    }
}