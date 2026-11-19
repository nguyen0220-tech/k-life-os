package kr.ac.catholic.klifeos.core.feature.timetable.port.out;

import kr.ac.catholic.klifeos.core.domain.Course;

import java.time.DayOfWeek;
import java.util.List;

public interface CoursePort {
    Course save(Course course);

    List<Course> getCoursesByTimetableIds(List<Long> timetableIds);

    List<Course> getTodayCoursesByUserId(Long userId, DayOfWeek today);
}
