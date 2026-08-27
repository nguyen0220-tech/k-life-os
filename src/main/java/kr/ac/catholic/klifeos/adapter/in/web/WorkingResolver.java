package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.WorkingContractDTO;
import kr.ac.catholic.klifeos.adapter.in.dto.WorkingOverview;
import kr.ac.catholic.klifeos.adapter.in.dto.WorkingTargetDTO;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.WorkingWebMapper;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.result.WorkingOverviewResult;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingContractByIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingOverviewByUserIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class WorkingResolver {
    private final GetWorkingContractByIdUseCase getWorkingContractByIdUseCase;
    private final GetWorkingOverviewByUserIdUseCase getWorkingOverviewByUserIdUseCase;

    @QueryMapping
    public WorkingOverview workingContracts(@Argument Long userId) {
        WorkingOverviewResult result = getWorkingOverviewByUserIdUseCase.execute(userId);
        List<WorkingContractDTO> workingContractDTOS = result.getWorkingContractResults().stream()
                .map(WorkingWebMapper::workingContractDTO)
                .toList();

        return new WorkingOverview(
                workingContractDTOS,
                result.getTotalJobs(),
                result.getThisMonth());
    }

    @QueryMapping
    public WorkingContractDTO workingContract(
            @AuthenticationPrincipal Long userId,
            @Argument Long id) {
        WorkingContractResult result = getWorkingContractByIdUseCase.execute(userId, id);
        return WorkingWebMapper.workingContractDTO(result);
    }

    @SchemaMapping(typeName = "WorkingContract")
    public WorkingTargetDTO target(WorkingContractDTO workingContract) {
        return workingContract.getTarget();
    }
}
