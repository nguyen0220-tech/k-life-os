package kr.ac.catholic.klifeos.core.feature.auth.port.in.usecase;

import java.util.List;
import java.util.Map;

public interface GetOauth2sLinkedByUserIdsUseCase {
    Map<Long, Boolean> execute(List<Long> userIds);
}
