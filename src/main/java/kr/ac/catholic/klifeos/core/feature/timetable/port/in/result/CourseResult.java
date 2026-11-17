package kr.ac.catholic.klifeos.core.feature.timetable.port.in.result;

import kr.ac.catholic.klifeos.core.domain.constant.CourseType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CourseResult {
    private Long id;
    private Long timetableId;
    private String courseName;
    private int credits;
    private CourseType type;
}
