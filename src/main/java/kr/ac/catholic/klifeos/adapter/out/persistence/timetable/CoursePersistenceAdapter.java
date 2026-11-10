package kr.ac.catholic.klifeos.adapter.out.persistence.timetable;

import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.SDataCourseRepository;
import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.mapper.CourseJpaMapper;
import kr.ac.catholic.klifeos.core.domain.Course;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.CoursePort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CoursePersistenceAdapter implements CoursePort {
    private final SDataCourseRepository courseRepository;

    @Override
    public Course save(Course course) {
        return CourseJpaMapper.toDomain(
                courseRepository.save(CourseJpaMapper.toEntity(course)));
    }
}
