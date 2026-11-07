package kr.ac.catholic.klifeos.core.feature.timetable.port.in.command;

import lombok.Getter;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Getter
@Setter
public class CourseCommand {
    private String courseName;
    private LocalTime startTime;
    private LocalTime endTime;
    private DayOfWeek dayOfWeek;
    private int credits;
}
