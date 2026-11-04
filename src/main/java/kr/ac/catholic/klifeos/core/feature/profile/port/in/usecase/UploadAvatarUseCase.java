package kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase;

public interface UploadAvatarUseCase {
    String execute(Long userId, byte[] fileData, String contentFile, String fileName);
}
