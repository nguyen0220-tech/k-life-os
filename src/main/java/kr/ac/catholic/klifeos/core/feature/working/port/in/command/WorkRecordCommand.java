package kr.ac.catholic.klifeos.core.feature.working.port.in.command;


import java.time.LocalDate;
import java.time.LocalTime;

public record WorkRecordCommand(
        Long workingContractId,
        LocalTime startTime,
        LocalTime endTime,
        LocalDate workingDay,
        LocalTime breakStartTime,
        LocalTime breakEndTime, Integer overtimeMinutes,
        String note) {

}
