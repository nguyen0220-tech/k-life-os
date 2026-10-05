package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.MonthlyWorkRecordSummaryResult;

import java.time.YearMonth;

public interface GetWorkRecordsByContractIdUseCase {
    MonthlyWorkRecordSummaryResult execute(Long contractId, YearMonth yearMonth, WorkingContract contract);
}
