package kr.ac.catholic.klifeos.adapter.in.web.working;

import kr.ac.catholic.klifeos.adapter.in.web.working.dto.*;
import kr.ac.catholic.klifeos.adapter.in.web.working.mapper.WorkingWebMapper;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.MonthlyWorkRecordSummaryResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingContractSummaryResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.result.WorkingOverviewResult;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.GetTotalWorksByUserId;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.GetWorkRecordsByContractIdUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.GetWorkingContractByIdUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.GetWorkingOverviewByUserIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RestController;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class WorkingResolver {
    private final GetWorkingContractByIdUseCase getWorkingContractByIdUseCase;
    private final GetWorkingOverviewByUserIdUseCase getWorkingOverviewByUserIdUseCase;
    private final GetWorkRecordsByContractIdUseCase getWorkRecordsByContractIdUseCase;
    private final GetTotalWorksByUserId getTotalWorksByUserId;

    @PreAuthorize("isAuthenticated()")
    @QueryMapping
    public WorkingOverview workingContracts(
            @AuthenticationPrincipal Long userId) {
        WorkingOverviewResult result = getWorkingOverviewByUserIdUseCase.execute(userId);
        List<WorkingContractOverviewDTO> workingContractDTOS = result.getWorkingContractResults().stream()
                .map(WorkingWebMapper::workingContractOverviewDTO)
                .toList();

        return new WorkingOverview(
                workingContractDTOS,
                result.getTotalJobs(),
                result.getThisMonth());
    }

    @PreAuthorize("isAuthenticated()")
    @QueryMapping
    public WorkingContractDTO workingContract(
            @AuthenticationPrincipal Long userId,
            @Argument Long id) {
        WorkingContractResult result = getWorkingContractByIdUseCase.execute(userId, id);
        return WorkingWebMapper.workingContractDTO(result);
    }

    @PreAuthorize("isAuthenticated()")
    @QueryMapping
    public List<WorkSummaryDTO> totalWorks(
            @AuthenticationPrincipal Long userId,
            @Argument YearMonth yearMonth) {

        List<WorkingContractSummaryResult> result = getTotalWorksByUserId.execute(
                userId, yearMonth
        );
        return WorkingWebMapper.toWorkSummaryDTO(result);
    }

    @SchemaMapping(typeName = "WorkingContract")
    public WorkingTargetDTO target(WorkingContractDTO workingContract) {
        return workingContract.getTarget();
    }

    @SchemaMapping(typeName = "WorkingContract")
    public WorkRecordListDTO thisMonthWorkRecords(
            WorkingContractDTO workingContract,
            @Argument YearMonth yearMonth) {
        Long workingContractId = workingContract.getId();

        MonthlyWorkRecordSummaryResult results = getWorkRecordsByContractIdUseCase
                .execute(workingContractId, yearMonth, WorkingWebMapper.toWorkingContract(workingContract));

        List<WorkRecordDTO> recordDTOS = results.getRecords().stream()
                .map(WorkingWebMapper::toWorkRecordDTO)
                .toList();


        return new WorkRecordListDTO(
                recordDTOS, results.getGrossSalary(), results.getTotalWorkTimeMinutes());

    }
}
