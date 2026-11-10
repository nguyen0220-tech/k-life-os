package kr.ac.catholic.klifeos.core.feature.timetable.port.out;

import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.domain.constant.Semester;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Optional;

public interface TimetablePort {
    Optional<Timetable> getTimetableById(Long id);

    List<Timetable> getAllTimetablesByUserId(Long userId);

    Optional<Timetable> getCurrentTimetable(Long userId, LocalDate date);

    boolean existByUserIdAndYearAndSemester(Long userId, Year year, Semester semester);

    boolean existsOverlappingPeriod(Long userId, LocalDate startDate, LocalDate endDate);

    void save(Timetable timetable);

    void deleteTimetableById(Long timetableId);
}
