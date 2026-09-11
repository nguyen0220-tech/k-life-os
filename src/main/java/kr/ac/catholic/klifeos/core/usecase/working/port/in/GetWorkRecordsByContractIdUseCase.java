package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.command.CalculateDailyWageCommand;
import kr.ac.catholic.klifeos.core.result.MonthlyWorkRecordSummaryResult;
import kr.ac.catholic.klifeos.core.result.WorkRecordResult;

import java.time.YearMonth;
import java.util.List;

public interface GetWorkRecordsByContractIdUseCase {
    MonthlyWorkRecordSummaryResult execute(Long contractId, YearMonth yearMonth, CalculateDailyWageCommand command);
}
