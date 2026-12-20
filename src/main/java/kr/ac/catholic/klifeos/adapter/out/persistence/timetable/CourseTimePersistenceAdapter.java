package kr.ac.catholic.klifeos.adapter.out.persistence.timetable;

import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.SDataCourseTimeRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.mapper.CourseTimeJpaMapper;
import kr.ac.catholic.klifeos.core.domain.CourseTime;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CourseTimePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CourseTimePersistenceAdapter implements CourseTimePort {
    private final SDataCourseTimeRepository courseTimeRepository;

    @Override
    public void saveAll(List<CourseTime> courseTimes) {
        courseTimeRepository.saveAll(CourseTimeJpaMapper.toEntity(courseTimes));
    }

    @Override
    public List<CourseTime> getAllByTimetableId(Long timetableId) {
        return courseTimeRepository.findAllWithCourseByCourseTimetableId(timetableId).stream()
                .map(CourseTimeJpaMapper::toFullDomain)
                .toList();
    }

    @Override
    public List<CourseTime> getAllByCourseIds(List<Long> courseIds) {
        return courseTimeRepository.findAllByCourseIds(courseIds).stream()
                .map(CourseTimeJpaMapper::toDomain)
                .toList();
    }

    @Override
    public List<CourseTime> getCourseTimesWithCourseByUserIdAndRange(Long userId, LocalDate startDate, LocalDate endDate) {
        return courseTimeRepository.findAllWithCourseByUserIdAndRange(userId,startDate,endDate).stream()
                .map(CourseTimeJpaMapper::toFullDomain)
                .toList();
    }

}
