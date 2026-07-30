package kr.ac.catholic.klifeos.core.usecase.profile;

import kr.ac.catholic.klifeos.core.domain.UserAvatar;
import kr.ac.catholic.klifeos.core.result.FileStorageResult;
import kr.ac.catholic.klifeos.core.usecase.profile.port.in.UploadAvatarUseCase;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.FileStoragePort;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserProfilePort;
import kr.ac.catholic.klifeos.core.usecase.profile.port.out.UserAvatarPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class UploadAvatarUseCaseImpl implements UploadAvatarUseCase {
    private final UserAvatarPort userAvatarPort;
    private final UserProfilePort profilePort;
    private final FileStoragePort fileStoragePort;

    @Override
    public String execute(Long userId, byte[] fileData, String fileName) {
        // 1. Upload file lên Cloud
        FileStorageResult storageResult = fileStoragePort.uploadFile(userId, fileData, fileName);

        // 2. Tìm hoặc tạo mới Domain
        UserAvatar userAvatar = userAvatarPort.findByUserId(userId)
                .orElseGet(() -> {
                    UserAvatar newUserAvatar = new UserAvatar();
                    newUserAvatar.setUser(profilePort.getReferenceById(userId));
                    return newUserAvatar;
                });

        String oldPublicId = userAvatar.getPublicId();

        // 3. Cập nhật thông tin và lưu DB
        userAvatar.setAvatar(storageResult.url(), storageResult.publicId());
        userAvatarPort.save(userAvatar);

        // 4. Xóa ảnh cũ (nếu có)
        if (oldPublicId != null) {
            fileStoragePort.deleteFile(oldPublicId);
        }

        return storageResult.url();
    }
}