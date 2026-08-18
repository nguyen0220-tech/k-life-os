package kr.ac.catholic.klifeos.adapter.out.persistence;

import kr.ac.catholic.klifeos.adapter.out.persistence.mapperjpa.WorkingJpaMapper;
import kr.ac.catholic.klifeos.adapter.out.persistence.repository.SDataWorkingContractRepository;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class WorkingPersistenceAdapter implements WorkingContractPort {
    private final SDataWorkingContractRepository workingContractRepository;

    @Override
    public void save(WorkingContract workingContract) {
        workingContractRepository.save(WorkingJpaMapper.toWorkingContractJpaEntity(workingContract));
    }
}
