package kr.ac.catholic.klifeos.core.feature.working.port.in.usercase;

public interface DeleteWorkingContractUseCase {
    String execute(Long userId, Long contractId);
}
