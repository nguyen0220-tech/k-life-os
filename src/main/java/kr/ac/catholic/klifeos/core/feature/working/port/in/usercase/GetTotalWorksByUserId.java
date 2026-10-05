package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingContractSummaryResult;

import java.time.YearMonth;
import java.util.List;

public interface GetTotalWorksByUserId {
    List<WorkingContractSummaryResult> execute(Long userId, YearMonth yearMonth);
}
