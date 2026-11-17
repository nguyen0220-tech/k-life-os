package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SDataCourseRepository extends JpaRepository<CourseJpaEntity, Long> {
    @Query("""
            SELECT c
            FROM CourseJpaEntity c
            WHERE c.timetable.id IN :timetableIds
            """)
    List<CourseJpaEntity> findAllByTimetableIds(@Param("timetableIds") List<Long> timetableIds);
}
