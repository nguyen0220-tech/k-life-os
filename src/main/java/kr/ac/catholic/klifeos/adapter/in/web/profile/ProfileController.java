package kr.ac.catholic.klifeos.adapter.in.web.profile;

import jakarta.validation.Valid;
import kr.ac.catholic.klifeos.adapter.in.shared.ApiResponse;
import kr.ac.catholic.klifeos.adapter.in.web.interceptor.RateLimit;
import kr.ac.catholic.klifeos.adapter.in.web.profile.dto.ChangePasswordRequest;
import kr.ac.catholic.klifeos.adapter.in.web.profile.dto.UpdateInfoRequest;
import kr.ac.catholic.klifeos.adapter.in.web.profile.dto.UpdateStudyRequest;
import kr.ac.catholic.klifeos.adapter.in.web.profile.dto.UpdateVisaRequest;
import kr.ac.catholic.klifeos.adapter.in.web.profile.mapper.ProfileWebMapper;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.ChangePasswordCommand;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateInfoCommand;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateStudyCommand;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.command.UpdateVisaCommand;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.*;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class ProfileController {
    private final UploadAvatarUseCase uploadAvatarUseCase;
    private final UpdateInfoUseCase updateInfoUseCase;
    private final UpdateVisaUseCase updateVisaUseCase;
    private final UpdateStudyUseCase updateStudyUseCase;
    private final ChangePasswordUseCase changePasswordUseCase;

    @PostMapping("/avatar")
    public ApiResponse<String> uploadAvatar(
            @AuthenticationPrincipal Long userId,
            @ModelAttribute MultipartFile file) throws IOException {

        String newAvatarUrl = uploadAvatarUseCase.execute(
                userId,
                file.getBytes(),
                file.getContentType(),
                file.getOriginalFilename()
        );

        return ApiResponse.success("성공", newAvatarUrl);
    }

    @CacheEvict(value = "userProfile", allEntries = true, cacheManager = "redisCacheManager")
    @PatchMapping("/info")
    public ApiResponse<String> updateInfo(
            @AuthenticationPrincipal Long userId,
            @RequestBody @Valid UpdateInfoRequest request) {

        UpdateInfoCommand command = new UpdateInfoCommand(
                request.getFirstName(), request.getLastName());

        String result = updateInfoUseCase.execute(userId, command);

        return ApiResponse.success(result);
    }

    @RateLimit(limit = 2)
    @CacheEvict(value = "userProfile", allEntries = true, cacheManager = "redisCacheManager")
    @PatchMapping("/visa")
    public ApiResponse<String> updateVisa(
            @AuthenticationPrincipal Long userId,
            @RequestBody UpdateVisaRequest request) {

        UpdateVisaCommand command = new UpdateVisaCommand(
                request.getVisa(), request.getVisaExpire());

        String result = updateVisaUseCase.execute(userId, command);

        return ApiResponse.success(result);
    }

    @CacheEvict(value = "userProfile", allEntries = true, cacheManager = "redisCacheManager")
    @PatchMapping("/study")
    public ApiResponse<String> updateStudy(
            @AuthenticationPrincipal Long userId,
            @RequestBody @Valid UpdateStudyRequest request) {

        UpdateStudyCommand command = ProfileWebMapper.toUpdateStudyCommand(request);

        String result = updateStudyUseCase.execute(userId, command);

        return ApiResponse.success(result);
    }

    @PostMapping("/password")
    public ApiResponse<String> changePassword(
            @AuthenticationPrincipal Long userId,
            @RequestHeader("Authorization") String authHeader,
            @RequestBody @Valid ChangePasswordRequest request) {

        String accessToken = authHeader.substring(7);
        ChangePasswordCommand command = ProfileWebMapper.toChangePasswordCommand(request);
        String response = changePasswordUseCase.execute(userId, command, accessToken);

        return ApiResponse.success(response);
    }
}
