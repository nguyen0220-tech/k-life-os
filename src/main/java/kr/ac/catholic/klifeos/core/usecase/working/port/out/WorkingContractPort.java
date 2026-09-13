package kr.ac.catholic.klifeos.core.usecase.working.port.out;

import kr.ac.catholic.klifeos.core.domain.WorkingContract;

import java.util.List;
import java.util.Optional;

public interface WorkingContractPort {
    Optional<WorkingContract> getById(Long id);

    List<WorkingContract> getAllByUserId(Long userId);

    void save(WorkingContract workingContract);

    void delete(WorkingContract workingContract);
}
