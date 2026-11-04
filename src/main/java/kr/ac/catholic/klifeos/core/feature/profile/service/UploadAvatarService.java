package kr.ac.catholic.klifeos.core.feature.profile.service;

import kr.ac.catholic.klifeos.core.domain.UserAvatar;
import kr.ac.catholic.klifeos.core.exception.UnsupportedFileException;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.FileStorageResult;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.UploadAvatarUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.AvatarUrlCachePort;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.FileStoragePort;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserAvatarPort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.Set;

@UseCase
@RequiredArgsConstructor
public class UploadAvatarService implements UploadAvatarUseCase {
    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of("image/jpeg", "image/png", "image/jpg");
    private final UserAvatarPort userAvatarPort;
    private final FileStoragePort fileStoragePort;
    private final UserPort userPort;
    private final AvatarUrlCachePort avatarUrlCachePort;

    @Override
    public String execute(Long userId, byte[] fileData, String contentFile, String fileName) {
        verificationFile(fileData, contentFile, fileName);

        // 1. Upload file lên Cloud
        FileStorageResult storageResult = fileStoragePort.uploadFile(userId, fileData, fileName);

        // 2. Tìm hoặc tạo mới Domain
        UserAvatar userAvatar = userAvatarPort.findByUserId(userId)
                .orElseGet(() -> {
                    UserAvatar newUserAvatar = new UserAvatar();
                    newUserAvatar.setUser(userPort.getReferenceById(userId));
                    return newUserAvatar;
                });

        String oldPublicId = userAvatar.getPublicId();
        String newAvatarUrl = storageResult.url();

        // 3. Cập nhật thông tin và lưu DB
        userAvatar.setAvatar(newAvatarUrl, storageResult.publicId());
        userAvatarPort.save(userAvatar);

        // 4. Xóa ảnh cũ (nếu có)
        if (oldPublicId != null) {
            fileStoragePort.deleteFile(oldPublicId);
        }

        avatarUrlCachePort.updateSingleAvatarCache(userId, newAvatarUrl);
        return storageResult.url();
    }

    private void verificationFile(byte[] fileData, String contentFile, String fileName) {
        if (contentFile == null || !ALLOWED_CONTENT_TYPES.contains(contentFile)) {
            throw new UnsupportedFileException("JPG, PNG 파일만 지원합니다");
        }

        if (fileData != null) {
            String lowerCaseName = fileName.toLowerCase();
            if (!lowerCaseName.endsWith(".jpg") &&
                    !lowerCaseName.endsWith(".jpeg") &&
                    !lowerCaseName.endsWith(".png") &&
                    !lowerCaseName.endsWith(".heic") &&
                    !lowerCaseName.endsWith(".heif")) {
                throw new UnsupportedFileException(".jpg, .jpeg, .png, .heic, .heif 파일만 지원합니다");
            }
        }
    }
}