package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Optional;

@Repository
public interface SDataCourseRepository extends JpaRepository<CourseJpaEntity, Long> {

    @Query("""
            SELECT c
            FROM CourseJpaEntity c
            JOIN FETCH c.timetable
            WHERE c.id = :courseId
            """)
    Optional<CourseJpaEntity> findCourserWithTimetableByCourseId(@Param("courseId") Long courseId);

    @Query("""
            SELECT c
            FROM CourseJpaEntity c
            WHERE c.timetable.id IN :timetableIds
            """)
    List<CourseJpaEntity> findAllByTimetableIds(@Param("timetableIds") List<Long> timetableIds);

    @Query("""
            SELECT c
            FROM CourseJpaEntity c
            JOIN CourseTimeJpaEntity ct ON c.id = ct.course.id
            WHERE c.timetable.user.id = :userId
              AND ct.dayOfWeek = :today
            """)
    List<CourseJpaEntity> findTodayCoursesByUserId(
            @Param("userId") Long userId,
            @Param("today") DayOfWeek today);

    @Modifying
    @Query("""
            DELETE FROM CourseJpaEntity c WHERE c.id = :courseId
            """)
    void customDeleteCourseById(@Param("courseId") Long courseId);
}
