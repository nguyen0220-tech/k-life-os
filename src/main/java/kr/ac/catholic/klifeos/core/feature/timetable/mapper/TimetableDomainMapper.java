package kr.ac.catholic.klifeos.core.feature.timetable.mapper;

import kr.ac.catholic.klifeos.core.domain.Course;
import kr.ac.catholic.klifeos.core.domain.CourseTime;
import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.CourseTimeResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TimetableResult;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.result.TodayCourseResult;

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

    public static CourseResult toCourseResult(Course course) {
        CourseResult result = new CourseResult();
        result.setId(course.getId());
        result.setTimetableId(course.getTimetable().getId());
        result.setCourseName(course.getCourseName());
        result.setCredits(course.getCredits());
        result.setType(course.getType());

        return result;
    }

    public static TodayCourseResult toTodayCourseResult(Course course) {
        return new TodayCourseResult(
                course.getId(),
                course.getCourseName(),
                course.getCredits(),
                course.getType()
        );
    }

    public static CourseTimeResult toCourseTimeResult(CourseTime courseTime) {
        CourseTimeResult result = new CourseTimeResult();
        result.setId(courseTime.getId());
        result.setStartTime(courseTime.getStartTime());
        result.setEndTime(courseTime.getEndTime());
        result.setDayOfWeek(courseTime.getDayOfWeek());
        result.setLocation(courseTime.getLocation());

        return result;
    }
}
