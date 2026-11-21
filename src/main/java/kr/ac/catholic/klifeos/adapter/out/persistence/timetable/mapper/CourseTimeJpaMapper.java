package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.CourseJpaEntity;
import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.CourseTimeJpaEntity;
import kr.ac.catholic.klifeos.core.domain.Course;
import kr.ac.catholic.klifeos.core.domain.CourseTime;

import java.util.List;

public class CourseTimeJpaMapper {
    public static List<CourseTimeJpaEntity> toEntity(List<CourseTime> courseTimes) {
        return courseTimes.stream()
                .map(CourseTimeJpaMapper::toEntity)
                .toList();
    }

    private static CourseTimeJpaEntity toEntity(CourseTime domain) {
        CourseTimeJpaEntity entity = new CourseTimeJpaEntity();
        entity.setId(domain.getId());
        CourseJpaEntity courseJpaEntityProxy = new CourseJpaEntity();
        courseJpaEntityProxy.setId(domain.getCourse().getId());
        entity.setCourse(courseJpaEntityProxy);
        entity.setStartTime(domain.getStartTime());
        entity.setEndTime(domain.getEndTime());
        entity.setDayOfWeek(domain.getDayOfWeek());
        entity.setLocation(domain.getLocation());

        return entity;
    }

    public static CourseTime toDomain(CourseTimeJpaEntity entity) {
        CourseTime domain = new CourseTime();
        domain.setId(entity.getId());
        Course courseProxy = new Course();
        courseProxy.setId(entity.getCourse().getId());
        domain.setCourse(courseProxy);
        domain.setStartTime(entity.getStartTime());
        domain.setEndTime(entity.getEndTime());
        domain.setDayOfWeek(entity.getDayOfWeek());
        domain.setLocation(entity.getLocation());

        return domain;
    }

    public static CourseTime toFullDomain(CourseTimeJpaEntity entity) {
        CourseTime domain = new CourseTime();
        domain.setId(entity.getId());
        domain.setCourse(CourseJpaMapper.toDomain(entity.getCourse()));
        domain.setStartTime(entity.getStartTime());
        domain.setEndTime(entity.getEndTime());
        domain.setDayOfWeek(entity.getDayOfWeek());
        domain.setLocation(entity.getLocation());

        return domain;
    }
}
