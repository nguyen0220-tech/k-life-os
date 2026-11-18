package kr.ac.catholic.klifeos.core.domain;

import kr.ac.catholic.klifeos.core.domain.constant.CourseType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Locale;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Course {
    private static final int MIN_CREDITS = 0;
    private static final int MAX_CREDITS = 10;

    private Long id;
    private Timetable timetable;
    private String courseName;
    private int credits;
    private CourseType type;

    public void updateInfo(String courseName, int credits, CourseType type) {
        this.courseName = normalizeCourseName(courseName);
        setCourseCredits(credits);
        this.type = type;
    }

    private void setCourseCredits(int credits) {
        if (credits <= MIN_CREDITS || credits > MAX_CREDITS) {
            throw new IllegalArgumentException("유효한 학점을 입력하세요");
        }
        this.credits = credits;
    }

    private String normalizeCourseName(String courseName) {
        return courseName.trim()
                .replaceAll("\\s+", " ")
                .toUpperCase(Locale.ROOT);
    }
}
