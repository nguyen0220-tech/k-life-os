package kr.ac.catholic.klifeos.core.domain;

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
public class CourseTime {
    private Long id;
    private Course course;
    private LocalTime start;
    private LocalTime end;
    private DayOfWeek dayOfWeek;
    private String location;

    public void updateInfo(LocalTime start, LocalTime end, DayOfWeek dayOfWeek, String location) {
        setCourseTime(start, end);
        this.dayOfWeek = dayOfWeek;
        this.location = location;
    }

    private void setCourseTime(LocalTime start, LocalTime end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException("학기 시작일과 종료일은 필수 입력 항목입니다.");
        }

        if (start.isAfter(end)) {
            throw new IllegalArgumentException("학기 시작일은 종료일보다 늦을 수 없습니다.");
        }

        if (start.equals(end)) {
            throw new IllegalArgumentException("학기 기간은 최소 1일 이상이어야 합니다.");
        }
        this.start = start;
        this.end = end;
    }
}
