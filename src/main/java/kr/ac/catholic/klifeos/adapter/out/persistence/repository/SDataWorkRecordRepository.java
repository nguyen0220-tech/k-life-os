package kr.ac.catholic.klifeos.adapter.out.persistence.repository;

import kr.ac.catholic.klifeos.adapter.out.persistence.entity.WorkRecordJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SDataWorkRecordRepository extends JpaRepository<WorkRecordJpaEntity, Long> {
}
