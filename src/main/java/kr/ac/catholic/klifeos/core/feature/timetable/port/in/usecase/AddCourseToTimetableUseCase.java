package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.CourseCommand;

public interface AddCourseToTimetableUseCase {
    void execute(Long userId, Long timetableId, CourseCommand command);
}
