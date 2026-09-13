package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.command.CalculateWageCommand;
import kr.ac.catholic.klifeos.core.result.MonthlyWorkRecordSummaryResult;

import java.time.YearMonth;

public interface GetWorkRecordsByContractIdUseCase {
    MonthlyWorkRecordSummaryResult execute(Long contractId, YearMonth yearMonth, CalculateWageCommand command);
}
