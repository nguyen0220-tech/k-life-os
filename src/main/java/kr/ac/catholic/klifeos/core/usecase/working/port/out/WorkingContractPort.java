package kr.ac.catholic.klifeos.core.usecase.working.port.out;

import kr.ac.catholic.klifeos.core.domain.WorkingContract;

public interface WorkingContractPort {
    void save(WorkingContract workingContract);
}
