package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.HolidayJpaEntity;
import kr.ac.catholic.klifeos.core.domain.Holiday;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Set;

@Repository
public interface SDataHolidayRepository extends JpaRepository<HolidayJpaEntity, Long> {
    @Modifying
    @Query("""
            DELETE FROM HolidayJpaEntity h
                   WHERE h.date BETWEEN :firstYear AND :lastYear
            """)
    void customDelete(LocalDate firstYear, LocalDate lastYear);

    @Query("""
            SELECT DISTINCT h
            FROM HolidayJpaEntity h
            WHERE h.date BETWEEN :firstMonth AND :lastMonth
            """)
    Set<HolidayJpaEntity> findAllDates(LocalDate firstMonth, LocalDate lastMonth);
}
