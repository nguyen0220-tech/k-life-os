package kr.ac.catholic.klifeos.adapter.in.web;

import kr.ac.catholic.klifeos.adapter.in.dto.ApiResponse;
import kr.ac.catholic.klifeos.core.usecase.port.in.profile.UploadAvatarUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("profile")
@RequiredArgsConstructor
public class ProfileController {
    private final UploadAvatarUseCase uploadAvatarUseCase;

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
}
