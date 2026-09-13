package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.WorkRecordJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface SDataWorkRecordRepository extends JpaRepository<WorkRecordJpaEntity, Long> {
    boolean existsByContractIdAndWorkingDay(Long contractId, LocalDate workingDay);

    @Query("""
            SELECT wr
            FROM WorkRecordJpaEntity wr
            WHERE wr.contract.id = :contractId AND  wr.workingDay BETWEEN :firstDay AND :lastDay
            """)
    List<WorkRecordJpaEntity> findThisMonthRecords(
            @Param("contractId") Long contractId,
            @Param("firstDay") LocalDate firstDay,
            @Param("lastDay") LocalDate lastDay);

    @Query("""
            SELECT wr
            FROM WorkRecordJpaEntity wr
            WHERE wr.contract.id IN :contractIds AND  wr.workingDay BETWEEN :firstDay AND :lastDay
            """)
    List<WorkRecordJpaEntity> findAllByContractIs(
            @Param("contractIds") List<Long> contractIds,
            @Param("firstDay") LocalDate firstDay,
            @Param("lastDay") LocalDate lastDay);
}
