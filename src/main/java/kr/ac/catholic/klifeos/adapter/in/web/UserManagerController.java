package kr.ac.catholic.klifeos.adapter.in.web;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.dto.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.dto.BlockUserRequest;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.UserBlockUseCase;
import kr.ac.catholic.klifeos.core.usecase.usermanager.port.in.UserUnblockUserCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("user/manager")
@RequiredArgsConstructor
public class UserManagerController {
    private final UserBlockUseCase userBlockUseCase;
    private final UserUnblockUserCase userUnblockUserCase;

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("{userId}/block")
    public ApiResponse<String> blockUser(@PathVariable Long userId,
                                         @Valid @RequestBody BlockUserRequest request) {
        String response = userBlockUseCase.execute(userId, request.getReason());

        return ApiResponse.success(response);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("{userId}/unblock")
    public ApiResponse<String> unblockUser(@PathVariable Long userId) {
        String response = userUnblockUserCase.execute(userId);

        return ApiResponse.success(response);
    }
}
