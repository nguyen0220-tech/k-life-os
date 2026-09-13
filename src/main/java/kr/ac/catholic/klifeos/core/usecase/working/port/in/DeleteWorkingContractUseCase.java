package kr.ac.catholic.klifeos.core.usecase.working.port.in;

public interface DeleteWorkingContractUseCase {
    String execute(Long userId, Long contractId);
}
