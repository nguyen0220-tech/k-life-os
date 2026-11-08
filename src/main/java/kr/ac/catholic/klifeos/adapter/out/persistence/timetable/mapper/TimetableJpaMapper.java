package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.mapper;

import kr.ac.catholic.klifeos.adapter.out.persistence.auth.mapper.UserJpaMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data.TimetableJpaEntity;
import kr.ac.catholic.klifeos.core.domain.Timetable;

public class TimetableJpaMapper {
    public static TimetableJpaEntity toEntity(Timetable domain) {
        TimetableJpaEntity entity = new TimetableJpaEntity();
        entity.setId(domain.getId());
        entity.setUser(UserJpaMapper.toEntity(domain.getUser()));
        entity.setStartDate(domain.getStartDate());
        entity.setEndDate(domain.getEndDate());
        entity.setYear(domain.getYear());
        entity.setSemester(domain.getSemester());

        return entity;
    }

    public static Timetable toDomain(TimetableJpaEntity entity) {
        Timetable domain = new Timetable();
        domain.setId(entity.getId());
        domain.setUser(UserJpaMapper.toDomainProxy(entity.getUser()));
        domain.setStartDate(entity.getStartDate());
        domain.setEndDate(entity.getEndDate());
        domain.setYear(entity.getYear());
        domain.setSemester(entity.getSemester());

        return domain;
    }
}
