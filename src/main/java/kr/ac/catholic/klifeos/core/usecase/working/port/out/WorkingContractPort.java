package kr.ac.catholic.klifeos.core.usecase.working.port.out;

import kr.ac.catholic.klifeos.core.domain.WorkingContract;

import java.util.Optional;

public interface WorkingContractPort {
    Optional<WorkingContract> getById(Long id);

    void save(WorkingContract workingContract);
}
