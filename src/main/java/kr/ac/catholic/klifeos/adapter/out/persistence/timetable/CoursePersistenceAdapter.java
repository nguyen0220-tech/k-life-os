package kr.ac.catholic.klifeos.adapter.out.persistence.timetable;

import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.SDataCourseRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.mapper.CourseJpaMapper;
import kr.ac.catholic.klifeos.core.domain.Course;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CoursePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CoursePersistenceAdapter implements CoursePort {
    private final SDataCourseRepository courseRepository;

    @Override
    public Optional<Course> getCourseById(Long courseId) {
        return courseRepository.findCourserWithTimetableByCourseId(courseId)
                .map(CourseJpaMapper::toFullDomain);
    }

    @Override
    public Course save(Course course) {
        return CourseJpaMapper.toDomain(
                courseRepository.save(CourseJpaMapper.toEntity(course)));
    }

    @Override
    public List<Course> getCoursesByTimetableIds(List<Long> timetableIds) {
        return courseRepository.findAllByTimetableIds(timetableIds).stream()
                .map(CourseJpaMapper::toDomain)
                .toList();
    }

    @Override
    public List<Course> getTodayCoursesByUserId(Long userId, DayOfWeek today) {
        return courseRepository.findTodayCoursesByUserId(userId, today).stream()
                .map(CourseJpaMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteCourseById(Long courseId) {
        courseRepository.customDeleteCourseById(courseId);
    }
}
