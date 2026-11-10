package kr.ac.catholic.klifeos.core.feature.timetable.port.in.command;

import lombok.Getter;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalTime;

@Getter
@Setter
public class CourseTimeCommand {
    private LocalTime start;
    private LocalTime end;
    private DayOfWeek dayOfWeek;
    private String location;
}
