package kr.ac.catholic.klifeos.adapter.in.web.manager;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.shared.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.web.manager.dto.BlockUserRequest;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.UserBlockUseCase;
import kr.ac.catholic.klifeos.core.feature.manager.port.in.usecase.UserUnblockUserCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/manager")
@RequiredArgsConstructor
public class UserManagerController {
    private final UserBlockUseCase userBlockUseCase;
    private final UserUnblockUserCase userUnblockUserCase;

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/{userId}/block")
    public ApiResponse<String> blockUser(@PathVariable Long userId,
                                         @Valid @RequestBody BlockUserRequest request) {
        String response = userBlockUseCase.execute(userId, request.getReason());

        return ApiResponse.success(response);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/{userId}/unblock")
    public ApiResponse<String> unblockUser(@PathVariable Long userId) {
        String response = userUnblockUserCase.execute(userId);

        return ApiResponse.success(response);
    }
}
