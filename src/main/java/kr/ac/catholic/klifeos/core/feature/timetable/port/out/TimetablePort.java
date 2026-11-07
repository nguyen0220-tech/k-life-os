package kr.ac.catholic.klifeos.core.feature.timetable.port.out;

import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.domain.constant.Semester;

import java.time.LocalDate;
import java.time.Year;

public interface TimetablePort {
    boolean existByUserIdAndYearAndSemester(Long userId, Year year, Semester semester);

    boolean existsOverlappingPeriod(Long userId, LocalDate startDate, LocalDate endDate);

    void save(Timetable timetable);
}
