package kr.ac.catholic.klifeos.core.command;

import java.time.LocalTime;

public record UpdateWorkRecordCommand(
        LocalTime startTime,
        LocalTime endTime,
        LocalTime breakStartTime,
        LocalTime breakEndTime,
        Integer overtimeMinutes,
        String note) {
}
