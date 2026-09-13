package kr.ac.catholic.klifeos.core.usecase.working.port.in;

import kr.ac.catholic.klifeos.core.result.WorkingOverviewResult;

import java.time.YearMonth;

public interface GetWorkingOverviewByUserIdUseCase {
    WorkingOverviewResult execute(Long userId, YearMonth yearMonth);
}
