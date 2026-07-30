package kr.ac.catholic.klifeos.core.usecase.profile.port.in;

public interface UploadAvatarUseCase {
    String execute(Long userId, byte[] fileData, String fileName);
}
