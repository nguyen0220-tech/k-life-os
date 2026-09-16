package kr.ac.catholic.klifeos.core.usecase.working.port.in;

public interface DeleteWorkRecordUseCase {
    String execute(Long userId, Long recordId);
}
