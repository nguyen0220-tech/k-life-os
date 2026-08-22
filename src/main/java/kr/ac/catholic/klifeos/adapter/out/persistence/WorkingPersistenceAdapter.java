package kr.ac.catholic.klifeos.adapter.out.persistence;

import kr.ac.catholic.klifeos.adapter.out.persistence.mapperjpa.WorkingJpaMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataWorkingContractRepository;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class WorkingPersistenceAdapter implements WorkingContractPort {
    private final SDataWorkingContractRepository workingContractRepository;

    @Override
    public Optional<WorkingContract> getById(Long id) {
        return workingContractRepository
                .findById(id).map(WorkingJpaMapper::toDomain);
    }

    @Override
    public void save(WorkingContract workingContract) {
        workingContractRepository.save(WorkingJpaMapper.toEntity(workingContract));
    }
}
