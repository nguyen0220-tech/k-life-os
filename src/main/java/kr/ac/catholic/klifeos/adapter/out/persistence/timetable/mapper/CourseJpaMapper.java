package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.CourseJpaEntity;
import kr.ac.catholic.klifeos.core.domain.Course;

public class CourseJpaMapper {
    public static CourseJpaEntity toEntity(Course domain) {
        CourseJpaEntity entity = new CourseJpaEntity();
        entity.setId(domain.getId());
        entity.setTimetable(TimetableJpaMapper.toEntity(domain.getTimetable()));
        entity.setCourseName(domain.getCourseName());
        entity.setCredits(domain.getCredits());
        entity.setType(domain.getType());

        return entity;
    }

    public static Course toDomain(CourseJpaEntity entity) {
        Course domain = new Course();
        domain.setId(entity.getId());
        domain.setTimetable(TimetableJpaMapper.toDomain(entity.getTimetable()));
        domain.setCourseName(entity.getCourseName());
        domain.setCredits(entity.getCredits());
        domain.setType(entity.getType());

        return domain;
    }
}
