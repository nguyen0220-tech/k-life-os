package kr.ac.catholic.klifeos.core.feature.timetable.port.out;

import kr.ac.catholic.klifeos.core.domain.Course;

import java.util.List;

public interface CoursePort {
    void save(List<Course> courses);

    void save(Course course);
}
