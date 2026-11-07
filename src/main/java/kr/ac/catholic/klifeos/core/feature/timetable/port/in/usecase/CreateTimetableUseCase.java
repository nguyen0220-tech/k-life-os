package kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase;

import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.TimetableCommand;

public interface CreateTimetableUseCase {
    void execute(Long userId, TimetableCommand command);
}
