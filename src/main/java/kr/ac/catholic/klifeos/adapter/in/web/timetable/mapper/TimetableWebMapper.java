package kr.ac.catholic.klifeos.adapter.in.web.timetable.mapper;

import kr.ac.catholic.klifeos.adapter.in.web.timetable.dto.*;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.CourseCommand;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.CourseTimeCommand;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.TimetableCommand;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseTimeResult;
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

    public static CourseCommand toCourseCommand(CourseRequest request) {
        return new CourseCommand(
                request.getCourseName(),
                request.getCredits(),
                request.getType(),
                request.getCourseTimes().stream()
                        .map(TimetableWebMapper::toCourseTimeCommand)
                        .toList()
        );
    }

    public static CourseDTO toCourseDTO(CourseResult result) {
        return new CourseDTO(
                result.getId(),
                result.getTimetableId(),
                result.getCourseName(),
                result.getCredits(),
                result.getType()

        );
    }

    private static CourseTimeCommand toCourseTimeCommand(CourseTimeRequest request) {
        return new CourseTimeCommand(
                request.getStartTime(),
                request.getEndTime(),
                request.getDayOfWeek(),
                request.getLocation()
        );
    }

    public static CourseTimeDTO toCourseTimeDTO(CourseTimeResult result) {
        return new CourseTimeDTO(
                result.getId(),
                result.getStartTime(),
                result.getEndTime(),
                result.getDayOfWeek(),
                result.getLocation()
        );
    }
}
