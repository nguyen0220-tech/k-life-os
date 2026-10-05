package kr.ac.catholic.klifeos.core.feature.working.port.in.command;

public record UpdateWorkingContractCommand(
        String workingPlace,
        String note
) {
}
