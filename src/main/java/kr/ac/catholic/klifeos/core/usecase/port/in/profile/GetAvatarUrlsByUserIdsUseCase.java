package kr.ac.catholic.klifeos.core.usecase.port.in.profile;

import java.util.List;
import java.util.Map;

public interface GetAvatarUrlsByUserIdsUseCase {
    Map<Long, String> execute(List<Long> userId);
}
