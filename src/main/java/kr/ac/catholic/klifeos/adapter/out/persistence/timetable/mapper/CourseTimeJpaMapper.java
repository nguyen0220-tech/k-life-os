package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.CourseTimeJpaEntity;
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
        entity.setCourse(CourseJpaMapper.toEntity(domain.getCourse()));
        entity.setStart(domain.getStart());
        entity.setEnd(domain.getEnd());
        entity.setDayOfWeek(domain.getDayOfWeek());
        entity.setLocation(domain.getLocation());

        return entity;
    }

    public static CourseTime toDomain(CourseTimeJpaEntity entity) {
        CourseTime domain = new CourseTime();
        domain.setId(entity.getId());
        domain.setCourse(CourseJpaMapper.toDomain(entity.getCourse()));
        domain.setStart(entity.getStart());
        domain.setEnd(entity.getEnd());
        domain.setDayOfWeek(entity.getDayOfWeek());
        domain.setLocation(entity.getLocation());

        return domain;
    }
}
