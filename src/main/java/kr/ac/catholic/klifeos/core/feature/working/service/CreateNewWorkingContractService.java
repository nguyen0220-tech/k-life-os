package kr.ac.catholic.klifeos.core.feature.working.service;

import kr.ac.catholic.klifeos.core.feature.working.port.in.command.WorkingContractCommand;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import kr.ac.catholic.klifeos.core.domain.User;
import kr.ac.catholic.klifeos.core.domain.WorkingContract;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.feature.working.port.in.usercase.CreateNewWorkingContractUseCase;
import kr.ac.catholic.klifeos.core.feature.working.port.out.WorkingContractPort;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class CreateNewWorkingContractService implements CreateNewWorkingContractUseCase {
    private final WorkingContractPort workingContractPort;
    private final UserPort userPort;

    @Override
    public String execute(Long userId, WorkingContractCommand command) {
        WorkingContract workingContract = new WorkingContract();

        User user = userPort.getReferenceById(userId);
        workingContract.setUser(user);
        workingContract.createNewWorkingContract(command);

        workingContractPort.save(workingContract);

        return "새로 근무지를 추가했습니다";
    }
}
