package kr.ac.catholic.klifeos.core.usecase.working;

import kr.ac.catholic.klifeos.core.common.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.mapperdomain.WorkingDomainMapper;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.result.WorkingOverviewResult;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingOverviewByUserIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

import java.time.YearMonth;
import java.util.List;

@UseCase
@RequiredArgsConstructor
public class GetWorkingOverviewByUserIdUseCaseImpl implements GetWorkingOverviewByUserIdUseCase {
    private final WorkingContractPort workingContractPort;

    @Override
    public WorkingOverviewResult execute(Long userId) {
        List<WorkingContract> workingContracts = workingContractPort.getAllByUserId(userId);
        List<WorkingContractResult> workingContractResults = workingContracts.stream()
                .map(WorkingDomainMapper::toWorkingContractResult)
                .toList();

        int jobs = workingContractResults.isEmpty() ? 0 : workingContractResults.size();
        
        return new WorkingOverviewResult(
                workingContractResults,
                jobs,
                YearMonth.now()
        );
    }
}
