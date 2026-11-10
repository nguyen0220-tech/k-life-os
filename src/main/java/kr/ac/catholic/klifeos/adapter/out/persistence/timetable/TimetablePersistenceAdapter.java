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
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class TimetablePersistenceAdapter implements TimetablePort {
    private final SDataTimetableRepository timetableRepository;

    @Override
    public Optional<Timetable> getTimetableById(Long id) {
        return timetableRepository.findById(id)
                .map(TimetableJpaMapper::toDomain);
    }

    @Override
    public List<Timetable> getAllTimetablesByUserId(Long userId) {
        return timetableRepository.findAllByUserId(userId).stream()
                .map(TimetableJpaMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Timetable> getCurrentTimetable(Long userId, LocalDate date) {
        return timetableRepository.findCurrentTimetable(userId, date)
                .map(TimetableJpaMapper::toDomain);
    }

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

    @Override
    public void deleteTimetableById(Long timetableId) {
        timetableRepository.deleteTimetableByIdDirectly(timetableId);
    }
}
