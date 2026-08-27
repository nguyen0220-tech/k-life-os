package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.WorkingContractJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SDataWorkingContractRepository extends JpaRepository<WorkingContractJpaEntity, Long> {
    List<WorkingContractJpaEntity> findAllByUserId(Long userId);
}
