package kr.ac.catholic.klifeos.core.feature.profile.port.in.usecase;

import java.util.List;
import java.util.Map;

public interface GetAvatarUrlsByUserIdsUseCase {
    Map<Long, String> execute(List<Long> userId);
}
