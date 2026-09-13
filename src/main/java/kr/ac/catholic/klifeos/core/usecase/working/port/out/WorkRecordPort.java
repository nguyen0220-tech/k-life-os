package kr.ac.catholic.klifeos.core.usecase.working.port.out;

import kr.ac.catholic.klifeos.core.domain.WorkRecord;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public interface WorkRecordPort {
    boolean existingTodayRecord(Long contractId, LocalDate workingDay);

    void save(WorkRecord newWorkRecord);

    List<WorkRecord> getThisMonthWorkRecords(Long contractId, YearMonth yearMonth);

    List<WorkRecord> getThisMonthWorkRecordsByContractIds(List<Long> contractIds, YearMonth yearMonth);
}
