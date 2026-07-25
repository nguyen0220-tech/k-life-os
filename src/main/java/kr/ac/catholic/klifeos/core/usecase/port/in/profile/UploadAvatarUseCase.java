package kr.ac.catholic.klifeos.core.usecase.port.in.profile;

public interface UploadAvatarUseCase {
    String execute(Long userId, byte[] fileData, String fileName);
}
