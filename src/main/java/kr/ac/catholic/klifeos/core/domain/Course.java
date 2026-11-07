package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.domain.constant.CourseType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.DayOfWeek;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Course {
    private Long id;
    private Timetable timetable;
    private String courseName;
    private int credits;
    private CourseType type;

    public void create(String courseName, LocalTime startTime, LocalTime endTime, DayOfWeek dayOfWeek, int credits) {
        this.courseName = courseName;

        if (credits <= 0 || credits > 10) {
            throw new IllegalArgumentException("유효한 학점을 입력하세요");
        }
        this.credits = credits;
    }
}
