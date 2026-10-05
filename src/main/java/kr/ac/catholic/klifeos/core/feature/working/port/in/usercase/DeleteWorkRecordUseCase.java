package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

public interface DeleteWorkRecordUseCase {
    String execute(Long userId, Long recordId);
}
