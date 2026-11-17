package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SDataCourseTimeRepository extends JpaRepository<CourseTimeJpaEntity, Long> {
    @Query("""
                SELECT ct
                FROM CourseTimeJpaEntity ct
                JOIN ct.course c
                WHERE c.timetable.id = :timetableId
            """)
    List<CourseTimeJpaEntity> findAllByCourseTimetableId(@Param("timetableId") Long timetableId);

    @Query("""
            SELECT ct
            FROM CourseTimeJpaEntity ct
            WHERE ct.course.id IN :courseIds
            """)
    List<CourseTimeJpaEntity> findAllByCourseIds(@Param("courseIds") List<Long> courseIds);
}
