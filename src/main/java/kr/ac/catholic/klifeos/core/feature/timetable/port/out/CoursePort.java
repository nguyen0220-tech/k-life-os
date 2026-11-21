package kr.ac.catholic.klifeos.core.feature.timetable.port.out;

import kr.ac.catholic.klifeos.core.domain.Course;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;

public interface CoursePort {
    Optional<Course> getCourseById(Long courseId);

    Course save(Course course);

    List<Course> getCoursesByTimetableIds(List<Long> timetableIds);

    List<Course> getTodayCoursesByUserId(Long userId, DayOfWeek today);

    void deleteCourseById(Long courseId);
}
