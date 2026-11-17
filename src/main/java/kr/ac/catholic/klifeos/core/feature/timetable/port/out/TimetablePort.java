package kr.ac.catholic.klifeos.core.feature.timetable.port.out;

import kr.ac.catholic.klifeos.core.domain.Timetable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TimetablePort {
    Optional<Timetable> getTimetableById(Long id);

    List<Timetable> getAllTimetablesByUserId(Long userId);

    Optional<Timetable> getCurrentTimetable(Long userId, LocalDate date);

    void save(Timetable timetable);

    void deleteTimetableById(Long timetableId);
}
