package kr.ac.catholic.klifeos.core.feature.timetable.port.out;

import kr.ac.catholic.klifeos.core.domain.CourseTime;

import java.time.LocalDate;
import java.util.List;

public interface CourseTimePort {
    void saveAll(List<CourseTime> courseTimes);

    List<CourseTime> getAllByTimetableId(Long timetableId);

    List<CourseTime> getAllByCourseIds(List<Long> courseIds);

    List<CourseTime> getCourseTimesWithCourseByUserIdAndRange(Long userId, LocalDate startDate, LocalDate endDate);
}
