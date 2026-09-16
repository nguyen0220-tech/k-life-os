package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.WorkRecordJpaEntity;
import org.springframework.data.jpa.repository.EntityGraph;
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

    @EntityGraph(attributePaths = {"contract"})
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

    @EntityGraph(attributePaths = {"contract"})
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
}
