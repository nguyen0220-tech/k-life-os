package kr.ac.catholic.klifeos.core.command;

public record UpdateWorkingContractCommand(
        String workingPlace,
        String note
) {
}
