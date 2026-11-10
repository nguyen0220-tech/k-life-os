package kr.ac.catholic.klifeos.core.feature.timetable.mapper;

import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TimetableResult;

public class TimetableDomainMapper {
    public static TimetableResult toTimetableResult(Timetable timetable) {
        TimetableResult result = new TimetableResult();
        result.setId(timetable.getId());
        result.setStartDate(timetable.getStartDate());
        result.setEndDate(timetable.getEndDate());
        result.setYear(timetable.getYear());
        result.setSemester(timetable.getSemester().getKor());
        result.setOngoing(timetable.setOngoingByDate(
                result.getStartDate(), result.getEndDate()
        ));

        return result;
    }
}
