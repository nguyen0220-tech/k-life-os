package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.WorkRecordJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SDataWorkRecordRepository extends JpaRepository<WorkRecordJpaEntity, Long> {
    boolean existsByContractIdAndWorkingDay(Long contractId, LocalDate workingDay);

    //    @EntityGraph(attributePaths = {"contract"})
    @Query("""
            SELECT wr
            FROM WorkRecordJpaEntity wr
            WHERE wr.contract.id = :contractId AND  wr.workingDay BETWEEN :firstDay AND :lastDay
            """)
    List<WorkRecordJpaEntity> findAllByContractIdAndDateRange(
            @Param("contractId") Long contractId,
            @Param("firstDay") LocalDate firstDay,
            @Param("lastDay") LocalDate lastDay);

    @Query("""
            SELECT wr
            FROM WorkRecordJpaEntity wr
            WHERE wr.contract.id IN :contractIds AND  wr.workingDay BETWEEN :firstDay AND :lastDay
            """)
    List<WorkRecordJpaEntity> findAllByContractIdsAndDateRange(
            @Param("contractIds") List<Long> contractIds,
            @Param("firstDay") LocalDate firstDay,
            @Param("lastDay") LocalDate lastDay);

    @Query("""
            SELECT r
            FROM WorkRecordJpaEntity r
            JOIN FETCH r.contract
            WHERE r.id = :id
            """)
    Optional<WorkRecordJpaEntity> findRecordWithContractById(Long id);

    @Modifying
    @Query("""
            DELETE FROM WorkRecordJpaEntity r WHERE r.id = :id
            """)
    void deleteWorkRecordByIdDirectly(@Param("id") Long id);

    @Query("""
            SELECT wr
            FROM WorkRecordJpaEntity wr
            JOIN WorkingContractJpaEntity wc ON wr.contract = wc
            WHERE wc.user.id = :userId
              AND wr.workingDay BETWEEN :startOfWeek AND :endOfWeek
            """)
    List<WorkRecordJpaEntity> findWeeklyRecordsWithContract(
            @Param("userId") Long userId,
            @Param("startOfWeek") LocalDate startOfWeek,
            @Param("endOfWeek") LocalDate endOfWeek);
}
