package kr.ac.catholic.klifeos.core.feature.timetable.port.in.command;

import kr.ac.catholic.klifeos.core.domain.constant.CourseType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CourseCommand {
    private String courseName;
    private int credits;
    private CourseType type;
    private List<CourseTimeCommand> courseTimes;
}
