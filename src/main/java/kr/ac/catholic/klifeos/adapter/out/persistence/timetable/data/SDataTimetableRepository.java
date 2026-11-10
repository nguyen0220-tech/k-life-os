package kr.ac.catholic.klifeos.adapter.out.persistence.timetable.data;

import kr.ac.catholic.klifeos.core.domain.constant.Semester;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.Year;
import java.util.List;
import java.util.Optional;

@Repository
public interface SDataTimetableRepository extends JpaRepository<TimetableJpaEntity, Long> {
    @Query("""
            SELECT t
            FROM TimetableJpaEntity t
            WHERE t.startDate <= :date AND t.endDate >= :date
            """)
    Optional<TimetableJpaEntity> findCurrentTimetable(@Param("userId") Long userId, @Param("date") LocalDate date);

    boolean existsByUserIdAndYearAndSemester(Long userId, Year year, Semester semester);

    @Query("""
            SELECT CASE WHEN COUNT(t) > 0 THEN true ELSE false END
            FROM TimetableJpaEntity t
            WHERE t.user.id = :userId
              AND t.startDate <= :endDate
              AND t.endDate >= :startDate
            """)
    boolean existsOverlappingPeriod(
            @Param("userId") Long userId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);

    @Modifying
    @Query("""
            DELETE FROM TimetableJpaEntity t WHERE t.id = :id
            """)
    void deleteTimetableByIdDirectly(@Param("id") Long id);

    List<TimetableJpaEntity> findAllByUserId(Long userId);
}
