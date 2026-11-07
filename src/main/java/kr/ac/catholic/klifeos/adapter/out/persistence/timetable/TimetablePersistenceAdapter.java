package kr.ac.catholic.klifeos.adapter.out.persistence.timetable;

import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.SDataTimetableRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.mapper.TimetableJpaMapper;
import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.domain.constant.Semester;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetablePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Year;

@Component
@RequiredArgsConstructor
public class TimetablePersistenceAdapter implements TimetablePort {
    private final SDataTimetableRepository timetableRepository;

    @Override
    public boolean existByUserIdAndYearAndSemester(Long userId, Year year, Semester semester) {
        return timetableRepository.existsByUserIdAndYearAndSemester(userId, year, semester);
    }

    @Override
    public boolean existsOverlappingPeriod(Long userId, LocalDate startDate, LocalDate endDate) {
        return timetableRepository.existsOverlappingPeriod(userId, startDate, endDate);
    }

    @Override
    public void save(Timetable timetable) {
        timetableRepository.save(TimetableJpaMapper.toEntity(timetable));
    }
}
