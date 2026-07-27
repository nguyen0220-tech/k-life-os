package kr.ac.catholic.klifeos.core.usecase.port.out;

import kr.ac.catholic.klifeos.core.usecase.result.FileStorageResult;

public interface FileStoragePort {
    FileStorageResult uploadFile(Long userId, byte[] fileData, String fileName);

    void deleteFile(String publicId);
}
