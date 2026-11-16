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
public class CourseTime {
    private Long id;
    private Course course;
    private LocalTime startTime;
    private LocalTime endTime;
    private DayOfWeek dayOfWeek;
    private String location;

    public void updateInfo(LocalTime start, LocalTime end, DayOfWeek dayOfWeek, String location, CourseType courseType) {
        setCourseTime(start, end);
        this.dayOfWeek = dayOfWeek;
        setCourseLocation(courseType, location);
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
        this.startTime = start;
        this.endTime = end;
    }

    private void setCourseLocation(CourseType courseType, String location) {
        if (courseType == CourseType.OFFLINE) {
            if (location == null) {
                throw new IllegalArgumentException("수업 강의실은 입력 필수입니다.");
            }
            this.location = location;
        } else if (courseType == CourseType.ONLINE) {
            this.location = "온라인 강의";
        }
    }
}
