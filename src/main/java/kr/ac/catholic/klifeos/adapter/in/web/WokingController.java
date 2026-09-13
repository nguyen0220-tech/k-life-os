package kr.ac.catholic.klifeos.adapter.in.web;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.dto.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.dto.UpdateWorkingContractRequest;
import kr.ac.catholic.klifeos.adapter.in.dto.WorkRecordRequest;
import kr.ac.catholic.klifeos.adapter.in.dto.WorkingContractRequest;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.RequestToCommandMapper;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.CreateNewWorkRecordUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.CreateNewWorkingContractUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.DeleteWorkingContractUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.UpdateWorkingContractUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("working")
@RequiredArgsConstructor
public class WokingController {
    private final CreateNewWorkingContractUseCase createNewWorkingContractUseCase;
    private final CreateNewWorkRecordUseCase createNewWorkRecordUseCase;
    private final DeleteWorkingContractUseCase deleteWorkingContractUseCase;
    private final UpdateWorkingContractUseCase updateWorkingContractUseCase;

    @PostMapping("contract")
    public ApiResponse<String> createNewWorkingContract(
            @AuthenticationPrincipal Long userId,
            @RequestBody @Valid WorkingContractRequest request) {
        String response = createNewWorkingContractUseCase.execute(
                userId,
                RequestToCommandMapper.toWorkingContractCommand(request));

        return ApiResponse.success(response);
    }

    @PutMapping("contract/{contractId}")
    public ApiResponse<String> updateWorkingContract(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long contractId,
            @RequestBody @Valid UpdateWorkingContractRequest request) {

        String response = updateWorkingContractUseCase.execute(
                userId, contractId, RequestToCommandMapper.toUpdateWorkingContractCommand(request));

        return ApiResponse.success(response);
    }

    @DeleteMapping("contract/{contractId}")
    public ApiResponse<String> deleteWorkingContract(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long contractId) {
        String response = deleteWorkingContractUseCase.execute(userId, contractId);

        return ApiResponse.success(response);
    }

    @PostMapping("record")
    public ApiResponse<String> createNewWorkRecord(
            @AuthenticationPrincipal Long userId,
            @RequestBody @Valid WorkRecordRequest request) {

        String response = createNewWorkRecordUseCase.execute(
                userId,
                RequestToCommandMapper.toWorkRecordCommand(request));

        return ApiResponse.success(response);
    }
}
