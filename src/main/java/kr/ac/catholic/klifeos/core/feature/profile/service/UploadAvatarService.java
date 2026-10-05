package kr.ac.catholic.klifeos.core.feature.profile.service;

import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.UserAvatar;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.FileStorageResult;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase.UploadAvatarUseCase;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.AvatarUrlCachePort;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.FileStoragePort;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.UserAvatarPort;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class UploadAvatarService implements UploadAvatarUseCase {
    private final UserAvatarPort userAvatarPort;
    private final FileStoragePort fileStoragePort;
    private final UserPort userPort;
    private final AvatarUrlCachePort avatarUrlCachePort;

    @Override
    public String execute(Long userId, byte[] fileData, String fileName) {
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
}