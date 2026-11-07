package kr.ac.catholic.klifeos.adapter.in.web.timetable.mapper;

import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.TimetableRequest;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.TimetableCommand;

public class TimetableWebMapper {
    public static TimetableCommand toTimetableCommand(TimetableRequest request) {
        return new TimetableCommand(
                request.getStartDay(),
                request.getEndDay(),
                request.getYear(),
                request.getSemester()
        );
    }
}
