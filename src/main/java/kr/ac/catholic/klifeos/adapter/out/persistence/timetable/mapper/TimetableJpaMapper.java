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
}
