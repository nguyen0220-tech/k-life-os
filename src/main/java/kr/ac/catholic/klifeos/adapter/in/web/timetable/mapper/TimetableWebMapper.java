package kr.ac.catholic.klifeos.adapter.in.web.timetable.mapper;

import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.TimetableDTO;
import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.TimetableRequest;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.TimetableCommand;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TimetableResult;

public class TimetableWebMapper {
    public static TimetableCommand toTimetableCommand(TimetableRequest request) {
        return new TimetableCommand(
                request.getStartDay(),
                request.getEndDay(),
                request.getYear(),
                request.getSemester()
        );
    }

    public static TimetableDTO toTimetableDTO(TimetableResult result) {
        return new TimetableDTO(
                result.getId(),
                result.getStartDate(),
                result.getEndDate(),
                result.getYear(),
                result.getSemester(),
                result.isOngoing()
        );
    }
}
