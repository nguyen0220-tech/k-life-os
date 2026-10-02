package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.*;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.WorkingWebMapper;
import kr.ac.catholic.klifeos.core.result.MonthlyWorkRecordSummaryResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractSummaryResult;
import kr.ac.catholic.klifeos.core.result.WorkingOverviewResult;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetTotalWorksByUserId;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkRecordsByContractIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingContractByIdUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingOverviewByUserIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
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

    @QueryMapping
    public WorkingOverview workingContracts(
            @AuthenticationPrincipal Long userId,
            @Argument YearMonth yearMonth) {
        WorkingOverviewResult result = getWorkingOverviewByUserIdUseCase.execute(userId, yearMonth);
        List<WorkingContractOverviewDTO> workingContractDTOS = result.getWorkingContractResults().stream()
                .map(WorkingWebMapper::workingContractOverviewDTO)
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

    @QueryMapping
    public List<WorkSummaryDTO> totalWorks(
            @AuthenticationPrincipal Long userId,
            @Argument YearMonth yearMonth) {

        List<WorkingContractSummaryResult> result = getTotalWorksByUserId.execute(
                userId,
                yearMonth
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
