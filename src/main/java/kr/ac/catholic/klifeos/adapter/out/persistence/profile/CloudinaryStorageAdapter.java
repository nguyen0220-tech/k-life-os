package kr.ac.catholic.klifeos.adapter.out.persistence.profile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import kr.ac.catholic.klifeos.core.feature.profile.port.in.result.FileStorageResult;
import kr.ac.catholic.klifeos.core.feature.profile.port.out.FileStoragePort;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

@Component
public class CloudinaryStorageAdapter implements FileStoragePort {

    private final Cloudinary cloudinary;

    public CloudinaryStorageAdapter(Cloudinary cloudinary) {
        this.cloudinary = cloudinary;
    }

    @Override
    public FileStorageResult uploadFile(Long userId, byte[] fileData, String fileName) {
        try {
            Map<?, ?> result = cloudinary.uploader().upload(
                    fileData, ObjectUtils.asMap(
                            "folder", "media_" + userId,
                            "public_id", "user_id" + "_" + LocalDateTime.now(),
                            "overwrite", true));

            String url = (String) result.get("secure_url");
            String publicId = (String) result.get("public_id");

            return new FileStorageResult(url, publicId);

        } catch (Exception e) {
            throw new RuntimeException("Upload fail: ", e);
        }
    }

    @Async
    @Override
    public void deleteFile(String publicId) {
        if (publicId == null) return;

        try {
            Map<?, ?> result = cloudinary.uploader().destroy(
                    publicId,
                    ObjectUtils.emptyMap());

            String status = (String) result.get("result");

            if (!"ok".equals(status)) {
                throw new RuntimeException("Delete image failed");
            }

        } catch (Exception e) {
            throw new RuntimeException("Delete image failed", e);
        }
    }
}
