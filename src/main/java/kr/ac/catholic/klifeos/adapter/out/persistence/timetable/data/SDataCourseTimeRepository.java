package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;

@Repository
public interface SDataCourseTimeRepository extends JpaRepository<CourseTimeJpaEntity, Long> {
    @Query("""
                SELECT ct
                FROM CourseTimeJpaEntity ct
                JOIN FETCH ct.course c
                WHERE c.timetable.id = :timetableId
            """)
    List<CourseTimeJpaEntity> findAllWithCourseByCourseTimetableId(@Param("timetableId") Long timetableId);

    @Query("""
            SELECT ct
            FROM CourseTimeJpaEntity ct
            WHERE ct.course.id IN :courseIds
            """)
    List<CourseTimeJpaEntity> findAllByCourseIds(@Param("courseIds") List<Long> courseIds);

    @Query("""
            SELECT ct
            FROM CourseTimeJpaEntity ct
            WHERE ct.course.id IN :courseIds
              AND ct.dayOfWeek = :today
            """)
    List<CourseTimeJpaEntity> findTodayCourseTimes(
            @Param("courseIds") List<Long> courseIds,
            @Param("today") DayOfWeek today
    );
}
