package kr.ac.catholic.klifeos.core.usecase.profile.port.out;

import kr.ac.catholic.klifeos.core.result.FileStorageResult;

public interface FileStoragePort {
    FileStorageResult uploadFile(Long userId, byte[] fileData, String fileName);

    void deleteFile(String publicId);
}
