package kr.ac.catholic.klifeos.adapter.in.web;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.dto.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.dto.WorkRecordRequest;
import kr.ac.catholic.klifeos.adapter.in.dto.WorkingContractRequest;
import kr.ac.catholic.klifeos.adapter.in.web.mapperweb.RequestToCommandMapper;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.CreateNewWorkRecordUseCase;
import kr.ac.catholic.klifeos.core.usecase.working.port.in.CreateNewWorkingContractUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("working")
@RequiredArgsConstructor
public class WokingController {
    private final CreateNewWorkingContractUseCase createNewWorkingContractUseCase;
    private final CreateNewWorkRecordUseCase createNewWorkRecordUseCase;

    @PostMapping("contract")
    public ApiResponse<String> createNewWorkingContract(
            @AuthenticationPrincipal Long userId,
            @RequestBody @Valid WorkingContractRequest request) {
        String response = createNewWorkingContractUseCase.execute(
                userId,
                RequestToCommandMapper.toWorkingContractCommand(request));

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
