package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.WorkingContractJpaEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SDataWorkingContractRepository extends JpaRepository<WorkingContractJpaEntity, Long> {
    @EntityGraph(attributePaths = "contractualWorkingDays")
    List<WorkingContractJpaEntity> findAllByUserId(Long userId);

    @Modifying
    @Query("""
            DELETE FROM WorkingContractJpaEntity c WHERE c.id = :id
            """)
    void deleteWorkingContractByIdDirectly(@Param("id") Long id);

    @Query("""
             SELECT wc
             FROM WorkingContractJpaEntity wc
             LEFT JOIN FETCH wc.contractualWorkingDays c
             WHERE wc.id = :id
            """)
    Optional<WorkingContractJpaEntity> findWorkingContractWithJuHyuSuDangContractual(@Param("id") Long id);
}
