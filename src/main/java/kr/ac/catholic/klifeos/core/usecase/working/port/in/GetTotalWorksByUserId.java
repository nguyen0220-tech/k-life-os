package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.result.WorkingContractSummaryResult;

import java.time.YearMonth;
import java.util.List;

public interface GetTotalWorksByUserId {
    List<WorkingContractSummaryResult> execute(Long userId, YearMonth yearMonth);
}
