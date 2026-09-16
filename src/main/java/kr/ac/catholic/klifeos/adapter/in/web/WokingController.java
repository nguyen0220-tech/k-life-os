package kr.ac.catholic.klifeos.adapter.in.web;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.dto.*;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.RequestToCommandMapper;
import kr.ac.catholic.klifeos.core.command.UpdateWorkRecordCommand;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.*;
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
    private final DeleteWorkRecordUseCase deleteWorkRecordUseCase;
    private final UpdateWorkRecordUseCase updateWorkRecordUseCase;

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

    @PutMapping("record/{recordId}")
    public ApiResponse<String> updateWorkRecord(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long recordId,
            @RequestBody @Valid UpdateWorkRecordRequest request) {

        UpdateWorkRecordCommand command = RequestToCommandMapper.toUpdateWorkRecordCommand(request);

        String response = updateWorkRecordUseCase.execute(
                userId, recordId, command);

        return ApiResponse.success(response);

    }

    @DeleteMapping("record/{recordId}")
    public ApiResponse<String> deleteWorkRecord(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long recordId) {

        String response = deleteWorkRecordUseCase.execute(userId, recordId);
        return ApiResponse.success(response);
    }
}
