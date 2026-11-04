package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingOverviewResult;

public interface GetWorkingOverviewByUserIdUseCase {
    WorkingOverviewResult execute(Long userId);
}
