package kr.ac.catholic.klifeos.adapter.in.web.working;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.shared.*;
import kr.ac.catholic.klifeos.adapter.in.web.working.dto.UpdateWorkRecordRequest;
import kr.ac.catholic.klifeos.adapter.in.web.working.dto.UpdateWorkingContractRequest;
import kr.ac.catholic.klifeos.adapter.in.web.working.dto.WorkRecordRequest;
import kr.ac.catholic.klifeos.adapter.in.web.working.dto.WorkingContractRequest;
import kr.ac.catholic.klifeos.adapter.in.web.working.mapper.WorkingWebMapper;
import kr.ac.catholic.klifeos.core.feature.working.port.in.command.UpdateWorkRecordCommand;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.*;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/working")
@RequiredArgsConstructor
public class WokingController {
    private final CreateNewWorkingContractUseCase createNewWorkingContractUseCase;
    private final CreateNewWorkRecordUseCase createNewWorkRecordUseCase;
    private final DeleteWorkingContractUseCase deleteWorkingContractUseCase;
    private final UpdateWorkingContractUseCase updateWorkingContractUseCase;
    private final DeleteWorkRecordUseCase deleteWorkRecordUseCase;
    private final UpdateWorkRecordUseCase updateWorkRecordUseCase;

    @PostMapping("/contract")
    public ApiResponse<String> createNewWorkingContract(
            @AuthenticationPrincipal Long userId,
            @RequestBody @Valid WorkingContractRequest request) {
        String response = createNewWorkingContractUseCase.execute(
                userId,
                WorkingWebMapper.toWorkingContractCommand(request));

        return ApiResponse.success(response);
    }

    @PutMapping("/contract/{contractId}")
    public ApiResponse<String> updateWorkingContract(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long contractId,
            @RequestBody @Valid UpdateWorkingContractRequest request) {

        String response = updateWorkingContractUseCase.execute(
                userId, contractId, WorkingWebMapper.toUpdateWorkingContractCommand(request));

        return ApiResponse.success(response);
    }

    @CacheEvict(cacheNames = "workingContracts", key = "#userId", cacheManager = "redisCacheManager")
    @DeleteMapping("/contract/{contractId}")
    public ApiResponse<String> deleteWorkingContract(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long contractId) {
        String response = deleteWorkingContractUseCase.execute(userId, contractId);

        return ApiResponse.success(response);
    }

    @PostMapping("/contract/record")
    public ApiResponse<String> createNewWorkRecord(
            @AuthenticationPrincipal Long userId,
            @RequestBody @Valid WorkRecordRequest request) {

        String response = createNewWorkRecordUseCase.execute(
                userId,
                WorkingWebMapper.toWorkRecordCommand(request));

        return ApiResponse.success(response);
    }

    @PutMapping("/contract/record/{recordId}")
    public ApiResponse<String> updateWorkRecord(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long recordId,
            @RequestBody @Valid UpdateWorkRecordRequest request) {

        UpdateWorkRecordCommand command = WorkingWebMapper.toUpdateWorkRecordCommand(request);

        String response = updateWorkRecordUseCase.execute(
                userId, recordId, command);

        return ApiResponse.success(response);

    }

    @DeleteMapping("/contract/record/{recordId}")
    public ApiResponse<String> deleteWorkRecord(
            @AuthenticationPrincipal Long userId,
            @PathVariable Long recordId) {

        String response = deleteWorkRecordUseCase.execute(userId, recordId);
        return ApiResponse.success(response);
    }
}
