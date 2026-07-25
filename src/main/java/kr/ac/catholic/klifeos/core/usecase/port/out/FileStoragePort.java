package kr.ac.catholic.klifeos.core.usecase.port.out;

import kr.ac.catholic.klifeos.core.usecase.port.in.profile.FileStorageResult;

public interface FileStoragePort {
    FileStorageResult uploadFile(Long userId, byte[] fileData, String fileName);

    void deleteFile(String publicId);
}
