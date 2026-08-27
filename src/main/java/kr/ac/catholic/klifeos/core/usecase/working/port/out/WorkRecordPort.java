package kr.ac.catholic.klifeos.core.usecase.working.port.out;

import kr.ac.catholic.klifeos.core.domain.WorkRecord;

import java.time.LocalDate;

public interface WorkRecordPort {
    boolean existingTodayRecord(Long contractId, LocalDate workingDay);

    void save(WorkRecord newWorkRecord);
}
