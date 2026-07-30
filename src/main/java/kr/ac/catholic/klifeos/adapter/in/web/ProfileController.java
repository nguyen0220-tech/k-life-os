package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.dto.UpdateInfoRequest;
import kr.ac.catholic.klifeos.core.command.UpdateInfoCommand;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.UpdateInfoUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.UploadAvatarUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("profile")
@RequiredArgsConstructor
public class ProfileController {
    private final UploadAvatarUseCase uploadAvatarUseCase;
    private final UpdateInfoUseCase updateInfoUseCase;

    @PostMapping("avatar")
    public ApiResponse<String> uploadAvatar(
            @AuthenticationPrincipal Long userId,
            @ModelAttribute MultipartFile file) throws IOException {

        String newAvatarUrl = uploadAvatarUseCase.execute(
                userId,
                file.getBytes(),
                file.getOriginalFilename()
        );

        return ApiResponse.success("성공", newAvatarUrl);
    }

    @PatchMapping("info")
    public ApiResponse<String> updateInfo(
            @AuthenticationPrincipal Long userId,
            @RequestBody UpdateInfoRequest request
    ) {
        UpdateInfoCommand command = new UpdateInfoCommand(
                request.getFirstName(), request.getLastName());

        String result = updateInfoUseCase.execute(userId, command);

        return ApiResponse.success(result);
    }
}
