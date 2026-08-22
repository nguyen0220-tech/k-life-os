package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.WorkingContractDTO;
import kr.ac.catholic.klifeos.adapter.in.dto.WorkingTargetDTO;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.WorkingWebMapper;
import kr.ac.catholic.klifeos.core.result.WorkingContractResult;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.GetWorkingContractByIdUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class WorkingContractResolver {
    private final GetWorkingContractByIdUseCase getWorkingContractByIdUseCase;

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
