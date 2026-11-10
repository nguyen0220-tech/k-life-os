package kr.ac.catholic.klifeos.core.feature.timetable.port.out;

import kr.ac.catholic.klifeos.core.domain.Course;

public interface CoursePort {
    Course save(Course course);
}
