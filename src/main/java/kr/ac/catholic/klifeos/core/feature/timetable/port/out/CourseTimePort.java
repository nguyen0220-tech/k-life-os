package kr.ac.catholic.klifeos.core.feature.timetable.port.out;

import kr.ac.catholic.klifeos.core.domain.CourseTime;

import java.util.List;

public interface CourseTimePort {
    void saveAll(List<CourseTime> courseTimes);

    List<CourseTime> findAllByTimetableId(Long timetableId);
}
