package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.*;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.RequestToCommandMapper;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.WorkingWebMapper;
import kr.ac.catholic.klifeos.core.command.CalculateDailyWageCommand;
import kr.ac.catholic.klifeos.core.result.MonthlyWorkRecordSummaryResult;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.result.WorkingOverviewResult;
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

    @QueryMapping
    public WorkingOverview workingContracts(@AuthenticationPrincipal Long userId) {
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

    @SchemaMapping(typeName = "WorkingContract")
    public WorkRecordListDTO thisMonthWorkRecords(
            WorkingContractDTO workingContract,
            @Argument YearMonth yearMonth) {
        Long workingContractId = workingContract.getId();

        WorkingTargetDTO target = workingContract.getTarget();
        CalculateDailyWageCommand command = RequestToCommandMapper.convertToCalculateDailyWageCommand(
                target, workingContract.isPaidBreak(), workingContract.getBaseWage()
        );
        MonthlyWorkRecordSummaryResult results = getWorkRecordsByContractIdUseCase
                .execute(workingContractId, yearMonth, command);

        List<WorkRecordDTO> recordDTOS = results.getRecords().stream()
                .map(WorkingWebMapper::toWorkRecordDTO)
                .toList();


        return new WorkRecordListDTO(recordDTOS, results.getTotalSalary(), results.getTotalWorkTimeMinutes());

    }
}
