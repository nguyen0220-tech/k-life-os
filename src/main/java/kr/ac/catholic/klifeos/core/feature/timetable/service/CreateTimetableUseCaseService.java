package kr.ac.catholic.klifeos.core.feature.timetable.service;

import kr.ac.catholic.klifeos.core.domain.Timetable;
import kr.ac.catholic.klifeos.core.feature.manager.port.out.UserPort;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.command.TimetableCommand;
import kr.ac.catholic.klifeos.core.feature.timetable.port.in.usecase.CreateTimetableUseCase;
import kr.ac.catholic.klifeos.core.feature.timetable.port.out.TimetablePort;
import kr.ac.catholic.klifeos.core.shared.annotation.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class CreateTimetableUseCaseService implements CreateTimetableUseCase {

    private final TimetablePort timetablePort;
    private final UserPort userPort;

    @Override
    public void execute(Long userId, TimetableCommand command) {

        List<Timetable> existingTimetables =
                timetablePort.getAllTimetablesByUserId(userId);

        for (Timetable existing : existingTimetables) {
            existing.validateNewTimetable(
                    command.getYear(),
                    command.getSemester(),
                    command.getStartDay(),
                    command.getEndDay()
            );
        }

        Timetable timetable = new Timetable();

        timetable.updateInfo(
                userPort.getReferenceById(userId),
                command.getStartDay(),
                command.getEndDay(),
                command.getYear(),
                command.getSemester()
        );

        timetablePort.save(timetable);
    }
}