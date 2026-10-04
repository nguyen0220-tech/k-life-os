package kr.ac.catholic.klifeos.core.usecase.working.port.out;

import kr.ac.catholic.klifeos.core.domain.WorkRecord;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public interface WorkRecordPort {
    Optional<WorkRecord> getWorkRecordById(Long id);

    void deleteWorkRecordById(Long id);

    boolean existingTodayRecord(Long contractId, LocalDate workingDay);

    void save(WorkRecord newWorkRecord);

    List<WorkRecord> getWorkRecordsByContractIdAndDateRange(Long contractId, LocalDate rangeStartDate, LocalDate rangeEndDate);

    List<WorkRecord> getThisMonthWorkRecordsByContractIds(List<Long> contractIds, YearMonth yearMonth);

    List<WorkRecord> getWeeklyWorkRecordsWithContract(Long userId, LocalDate startOfWeek, LocalDate endOfWeek);

    List<WorkRecord> getWorkRecordsByContractIdsAndDateRange(List<Long> contractIds, LocalDate rangeStartDate, LocalDate rangeEndDate);
}
