package kr.ac.catholic.klifeos.core.feature.profile.port.out;

import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.FileStorageResult;

public interface FileStoragePort {
    FileStorageResult uploadFile(Long userId, byte[] fileData, String fileName);

    void deleteFile(String publicId);
}
